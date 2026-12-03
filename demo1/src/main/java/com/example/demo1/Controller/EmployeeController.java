package com.example.demo1.Controller;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo1.Model.EmployeeEntity;
import com.example.demo1.Service.EmployeeService;
@CrossOrigin (origins="*")
@RestController 
public class EmployeeController {
    public final EmployeeService service;
    public EmployeeController(EmployeeService service){
        this.service = service;
    }
    @GetMapping 
    public String name(){
        return "Hello world";
    }
    @PostMapping()
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity name ){
        return service.addEmployee(name);


    
    }
    @GetMapping("/getEmplo") 
    public List<EmployeeEntity> getEmplo(){
        return service.getAllEmployees();

    }
    @GetMapping ("/getId/{id}")
    public EmployeeEntity getbyid(@PathVariable Integer id){
        return service.getEmployeeById(id);
    }
   @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        try{
        service.deleteEmployeeById(id);
        return "deleted successfully";
        }
        catch(Exception e){
            return "error";
        }
    }
    @PutMapping("/update/{id}")
        public EmployeeEntity updateEmp(@PathVariable Integer id,
                                     @RequestBody EmployeeEntity emp) {
         return service.updateEmp(id, emp);
}
    
}
