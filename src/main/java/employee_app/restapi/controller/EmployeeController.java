package employee_app.restapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import employee_app.restapi.service.EmployeeService;
import employee_app.restapi.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    private EmployeeService employeeService;
    private ObjectMapper objectMapper;
    @Autowired
    public EmployeeController(EmployeeService theEmployeeService, ObjectMapper theObjectMapper) {
        employeeService = theEmployeeService;
        objectMapper = theObjectMapper;
    }

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployeeById(@PathVariable int employeeId){
        System.out.println("I got here");
        Employee theEmployee = employeeService.findById(employeeId);
        if(theEmployee == null){
            throw new RuntimeException("Employee Id not found - "+employeeId);
        }
        return theEmployee;
    }

    @PostMapping("/employees")
    public  Employee saveEmployee(@RequestBody Employee theEmployee){
        System.out.println("I am in the save routine");
        theEmployee.setId(0);
        Employee dbEmployee = employeeService.save(theEmployee);
        return  dbEmployee;
    }


    @PutMapping("/employees")
    public  Employee updateEmployee(@RequestBody Employee theEmployee){
        System.out.println("I am in the update routine");
        Employee dbEmployee = employeeService.save(theEmployee);
        return  dbEmployee;
    }

    @PatchMapping("/employees/{employeeId}")
    public  Employee patchEmployee(@PathVariable int employeeId, @RequestBody Map<String, Object> patchPayload){
        System.out.println("I am in the patch routine");
        Employee tempPayload = employeeService.findById(employeeId);
        if  (tempPayload == null){
            throw  new RuntimeException("Employee ID is not found "+employeeId);
        }

        if (patchPayload.containsKey("id")) {
            throw  new RuntimeException("Employee ID is not required in the body "+employeeId);
        }

        Employee patchedEmployee = apply(patchPayload, tempPayload);
        Employee dbEmployee = employeeService.save(patchedEmployee);
        return  dbEmployee;
    }

    @DeleteMapping("employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId){
        Employee theEmployee = employeeService.findById(employeeId);

        if(theEmployee == null){
            throw new RuntimeException("Employee ID is not found "+ theEmployee);
        }

        employeeService.deleteById(employeeId);

        return "Employee with ID "+employeeId+" is deleted";
    }

    private Employee apply(Map<String, Object> patchPayload, Employee tempPayload) {
        //Convert employee Obj to a JSON object Node
        ObjectNode employeeNode = objectMapper.convertValue(tempPayload, ObjectNode.class);

        //Convert patchPayload Obj to a JSON object Node
        ObjectNode patchNode = objectMapper.convertValue(patchPayload, ObjectNode.class);

        //Merge the patch update into employee Node
        employeeNode.setAll(patchNode);

        return objectMapper.convertValue(employeeNode, Employee.class);
    }
}
