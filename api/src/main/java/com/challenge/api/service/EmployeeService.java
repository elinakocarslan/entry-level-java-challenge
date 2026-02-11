package com.challenge.api.service;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImplementation;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class EmployeeService {

    private final Map<UUID, Employee> employees = new LinkedHashMap<>();

    public EmployeeService() {
        // acting as a db, seeding a few employees so GET endpoints return something
        EmployeeImplementation e1 = new EmployeeImplementation();
        e1.setUuid(UUID.randomUUID());
        e1.setFirstName("Alex");
        e1.setLastName("Kim");
        e1.setEmail("alex.kim@company.com");
        e1.setJobTitle("Software Engineer");
        e1.setAge(23);
        e1.setSalary(85000);
        e1.setContractHireDate(Instant.now());
        employees.put(e1.getUuid(), e1);

        EmployeeImplementation e2 = new EmployeeImplementation();
        e2.setUuid(UUID.randomUUID());
        e2.setFirstName("Sam");
        e2.setLastName("Patel");
        e2.setEmail("sam.patel@company.com");
        e2.setJobTitle("QA Engineer");
        e2.setAge(24);
        e2.setSalary(72000);
        e2.setContractHireDate(Instant.now());
        employees.put(e2.getUuid(), e2);
    }

    public List<Employee> getAll() {
        return new ArrayList<>(employees.values());
    }

    public Employee getByUuid(UUID uuid) {
        return employees.get(uuid);
    }

    public Employee create(CreateEmployeeRequest req) {
        EmployeeImplementation created = new EmployeeImplementation();

        created.setUuid(UUID.randomUUID());

        created.setFirstName(req.getFirstName());
        created.setLastName(req.getLastName());
        created.setEmail(req.getEmail());
        created.setJobTitle(req.getJobTitle());
        created.setAge(req.getAge());
        created.setSalary(req.getSalary());

        Instant hireDate = req.getContractHireDate();
        if (hireDate == null) {
            hireDate = Instant.now();
        }
        created.setContractHireDate(hireDate);
        created.setContractTerminationDate(null);

        String fullName = created.getFullName();
        if (StringUtils.hasText(fullName)) {
            created.setFullName(fullName);
        }

        employees.put(created.getUuid(), created);
        return created;
    }
}
