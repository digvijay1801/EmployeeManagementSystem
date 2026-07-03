package com.controller;

import com.entity.Employee;
import com.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @PostMapping("/addemp")
    public String addemp(@RequestBody Employee e){
        return service.addemp(e);
    }

    @GetMapping("/findallemp")
    public List<Employee> findallemp(){
        return service.findallemp();
    }

    @GetMapping("/findbyempid")
    public Employee findbyempid(@RequestParam int empid) {
        return service.findbyempid(empid);
    }

    @DeleteMapping("/deleteemp")
    public String deleteemp(@RequestParam int empid) {
        return service.deleteemp(empid);
    }

    @PutMapping("/updateemp")
    public String updateemp(@RequestParam int empid,@RequestBody Employee newemp) {
        return service.updateemp(empid,newemp);
    }

    @GetMapping("/findbyfirstname")
    public List<Employee>findbyfirstname(@RequestParam String firstname){
        return service.findbyfirstname(firstname);
    }

    @GetMapping("/findbylastname")
    public List<Employee>findbylastname(@RequestParam String lastname){
        return service.findbylastname(lastname);
    }

   @GetMapping("/findbydepartment")
    public List<Employee>findbydepartment(@RequestParam String dept){
        return service.findbydepartment(dept);
    }

   @GetMapping("/findbydesignation")
    public List<Employee>findbydesignation(@RequestParam String desig){
        return service.findbydesignation(desig);
    }
}
