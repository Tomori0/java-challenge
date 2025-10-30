package jp.co.axa.apidemo.services;

import jp.co.axa.apidemo.entities.Employee;
import jp.co.axa.apidemo.repositories.EmployeeRepository;
import jp.co.axa.apidemo.support.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;

    public void setEmployeeRepository(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    @Cacheable(value = "employees")
    public List<Employee> retrieveEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    @Cacheable(value = "employee", key = "#employeeId")
    public Employee getEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new NotFoundException("Employee not found with id=" + employeeId));
    }

    @Override
    @CacheEvict(value = {"employees", "employee"}, allEntries = true)
    public void saveEmployee(Employee employee){
        employeeRepository.save(employee);
    }

    @Override
    @CacheEvict(value = {"employees", "employee"}, allEntries = true)
    public void deleteEmployee(Long employeeId){
        if (!employeeRepository.existsById(employeeId)) {
            throw new NotFoundException("Employee not found with id=" + employeeId);
        }
        employeeRepository.deleteById(employeeId);
    }

    @Override
    @CacheEvict(value = {"employees", "employee"}, allEntries = true)
    public void updateEmployee(Employee employee) {
        Long id = employee.getId();
        if (id == null || !employeeRepository.existsById(id)) {
            throw new NotFoundException("Employee not found with id=" + id);
        }
        employeeRepository.save(employee);
    }
}