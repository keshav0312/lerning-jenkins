package com.example.employee;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
class EmployeeServiceTest {
    @Test void findsEmployee() {
        EmployeeRepository repository = mock(EmployeeRepository.class);
        Employee employee = new Employee();
        employee.setName("Test");
        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        assertEquals("Test", new EmployeeService(repository).getById(1L).getName());
    }
}
