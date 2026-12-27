package com.siva.emp_Management_Service;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class EmployeeController {
    ArrayList<Employee>arr=new ArrayList<>();
    @GetMapping("/getallEmployee")
    public ArrayList<Employee> getAllEEmployee(){
        return arr;
    }
    @PostMapping("/Employee")
    public void createEmployee(@RequestBody Employee ep){
        arr.add(ep);
    }
    @GetMapping( "/getEmployee/{id}")
    public Employee getEmployee(@PathVariable  int id){
        for(Employee ar:arr){
            if(ar.getId()==id){
                return ar;
            }
        }
        return null;
    }
    @DeleteMapping("/deleteEmployee/{id}")
    public void deleteEmployee(@PathVariable int id){
        for(Employee ar:arr){
            if(ar.id==id){
                arr.remove(arr.get(id));
            }
        }
    }
    @PutMapping("/updateEmployee/{id}")
    public void updateEmployee(@RequestBody Employee emp,@PathVariable int id){
        for(Employee ar:arr){
            if(ar.id==id){
                ar.setDepartment(emp.getDepartment());
                ar.setId(emp.getId());
                ar.setName(emp.getName());
                ar.setSalary(emp.getSalary());

            }
        }

    }
}
