package com.example.demo1.DAO;
import java.util.List;
import org.springframework.stereotype.Component;

import com.example.demo1.Model.EmployeeEntity;
import com.example.demo1.Repository.EmployeeRepository;

@Component 
public class EmployeeDAO {
    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository){
        this.repository = repository;
    }
    //inserting new row into the table
    public EmployeeEntity saveEmployee(EmployeeEntity employee){
        return repository.save(employee);
    }
    //read all students from a table
    public List<EmployeeEntity> getAllEmployee(){
        return repository.findAll();
    }
    //reading data by id
    public EmployeeEntity getEmployeeById(Integer id){
        return repository.findById(id).get();
    }
    //delete data by id
    public void deleteEmployeeById(Integer id){
         repository.deleteById(id);
    }
    //update data by id
    public EmployeeEntity updateEmployee(Integer id,EmployeeEntity employee){
        EmployeeEntity oldData = repository.findById(id).orElseThrow();
         oldData.setName(employee.getName());
         oldData.setDepartment(employee.getDepartment());
         oldData.setAge(employee.getAge());

         return repository.save(oldData);

    }
}
