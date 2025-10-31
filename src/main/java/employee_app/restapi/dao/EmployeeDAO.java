package employee_app.restapi.dao;

import employee_app.restapi.entity.Employee;

import java.util.List;

public interface EmployeeDAO {
    List<Employee> findAll();

    Employee save(Employee employee);

    Employee findById(int theId);

    void deleteById(int theId);
}
