package com.example.demo1.Service;
import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo1.DAO.EmployeeDAO;
import com.example.demo1.Model.EmployeeEntity;

@Service 
public class EmployeeService {
    private final EmployeeDAO dao;
    public EmployeeService(EmployeeDAO dao){
        this.dao = dao;
    }
    public EmployeeEntity addEmployee(EmployeeEntity employee){
        return dao.saveEmployee(employee);
    }
    public List<EmployeeEntity> getAllEmployees(){
        return dao.getAllEmployee();
    }
    public EmployeeEntity getEmployeeById(int id){
        return dao.getEmployeeById(id);
    }
     public void deleteEmployeeById(int id){
        dao.deleteEmployeeById(id);
    }
    public EmployeeEntity updateEmp(int id, EmployeeEntity employee) {
    return dao.updateEmployee(id,employee);
}
}
