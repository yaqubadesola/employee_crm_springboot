package employee_app.restapi.service;

import employee_app.restapi.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee save(Employee employee);

    Employee findById(int theId);

    void deleteById(int theId);
}
