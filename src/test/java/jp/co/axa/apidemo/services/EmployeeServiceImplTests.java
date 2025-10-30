package jp.co.axa.apidemo.services;

import jp.co.axa.apidemo.entities.Employee;
import jp.co.axa.apidemo.repositories.EmployeeRepository;
import jp.co.axa.apidemo.support.NotFoundException;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class EmployeeServiceImplTests {

    @Autowired
    private EmployeeService employeeService;

    @MockBean
    private EmployeeRepository employeeRepository;

    @Test(expected = NotFoundException.class)
    public void getEmployee_NotFound_Throws() {
        when(employeeRepository.findById(100L)).thenReturn(Optional.empty());
        employeeService.getEmployee(100L);
    }

    @Test
    public void getEmployee_IsCachedBetweenCalls() {
        Employee e = new Employee();
        e.setId(1L);
        e.setName("Bob");
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e));

        employeeService.getEmployee(1L);
        employeeService.getEmployee(1L);

        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    public void updateEmployee_ValidatesExists() {
        Employee e = new Employee();
        e.setId(5L);
        e.setName("Carol");
        when(employeeRepository.existsById(5L)).thenReturn(true);

        employeeService.updateEmployee(e);
        verify(employeeRepository, times(1)).save(e);
    }

    @Test(expected = NotFoundException.class)
    public void updateEmployee_NotExisting_Throws() {
        Employee e = new Employee();
        e.setId(7L);
        when(employeeRepository.existsById(7L)).thenReturn(false);
        employeeService.updateEmployee(e);
    }

    @Test
    public void retrieveEmployees_CachesList() {
        when(employeeRepository.findAll()).thenReturn(Arrays.asList(new Employee(), new Employee()));
        employeeService.retrieveEmployees();
        employeeService.retrieveEmployees();
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    public void deleteEmployee_ValidatesExists() {
        when(employeeRepository.existsById(9L)).thenReturn(true);
        employeeService.deleteEmployee(9L);
        verify(employeeRepository, times(1)).deleteById(9L);
    }
}
