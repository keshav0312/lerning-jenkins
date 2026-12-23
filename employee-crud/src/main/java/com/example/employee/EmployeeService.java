package com.example.employee;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@Service
public class EmployeeService {
    private final EmployeeRepository repository;
    public EmployeeService(EmployeeRepository repository) { this.repository = repository; }
    public List<Employee> getAll() { return repository.findAll(); }
    public Employee getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }
    public Employee create(Employee employee) { employee.setId(null); return repository.save(employee); }
    public Employee update(Long id, Employee input) {
        Employee employee = getById(id);
        employee.setName(input.getName());
        employee.setEmail(input.getEmail());
        employee.setDepartment(input.getDepartment());
        return repository.save(employee);
    }
    public void delete(Long id) { repository.delete(getById(id)); }
}
