package com.service;

import com.entity.Employee;
import com.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository erepo;

//    1) Method to add single record
    public String addemp(Employee e) {
        erepo.save(e);
        return "Employee record added successfully";
    }

//    2) find all record from table
    public List<Employee>findallemp(){
        return erepo.findAll();
    }

//    3)find employee by ID
    public Employee findbyempid(int empid) {
        return erepo.findById(empid).orElse(null);
    }

//    4)delete employee by empid
    public String deleteemp(int empid) {
        Employee existingemp = erepo.findById(empid).orElse(null);
        if(existingemp == null){
            return "No matching record found for given empid";
        }
        else {
            erepo.deleteById(empid);
            return "Employee record deleted successfully";
        }
    }


//   5) update employee by empid
    public String updateemp(int empid, Employee newemp) {

//        step 1. find matching record for empid
        Employee existingemp = erepo.findById(empid).orElse(null);

//        step 2. check is existingemp is empty or not
        if(existingemp == null){
            return "No matching record found for given empid";
        }

//        step 3. newemp
        if(newemp.getFirstname()==null && newemp.getLastname()==null && newemp.getMiddlename()==null &&newemp.getEmail()==null && newemp.getAddress()==null && newemp.getAdharno()==0 && newemp.getContactno()==0 && newemp.getDob()==null && newemp.getPanno()==null && newemp.getProfile()==null && newemp.getDepartment()==null && newemp.getExp()==0 && newemp.getSalary()==0 && newemp.getWorklocation()==null && newemp.getStatus()==null && newemp.getReportingmanager()==null&&newemp.getJoiningdate()==null&&newemp.getDesignation()==null&&newemp.getGender()==null){
            return "No new data provided for updation";
        }
        if(newemp.getFirstname() !=null){
            existingemp.setFirstname(newemp.getFirstname());
        }
        if(newemp.getLastname() !=null){
            existingemp.setLastname(newemp.getLastname());
        }
        if(newemp.getMiddlename() !=null){
            existingemp.setMiddlename(newemp.getMiddlename());
        }
        if(newemp.getEmail() !=null){
            existingemp.setEmail(newemp.getEmail());
        }
        if(newemp.getAddress() !=null){
            existingemp.setAddress(newemp.getAddress());
        }
        if(newemp.getAdharno() != 0){
            existingemp.setAdharno(newemp.getAdharno());
        }
        if(newemp.getContactno() != 0){
            existingemp.setContactno(newemp.getContactno());
        }
        if(newemp.getDob() !=null){
            existingemp.setDob(newemp.getDob());
        }
        if(newemp.getPanno() !=null){
            existingemp.setPanno(newemp.getPanno());
        }
        if(newemp.getProfile() !=null){
            existingemp.setProfile(newemp.getProfile());
        }
        if(newemp.getDepartment() !=null){
            existingemp.setDepartment(newemp.getDepartment());
        }
        if(newemp.getExp() != 0){
            existingemp.setExp(newemp.getExp());
        }
        if(newemp.getSalary() != 0){
            existingemp.setSalary(newemp.getSalary());
        }
        if(newemp.getWorklocation() !=null){
            existingemp.setWorklocation(newemp.getWorklocation());
        }
        if(newemp.getStatus() !=null){
            existingemp.setStatus(newemp.getStatus());
        }
        if(newemp.getReportingmanager() !=null){
            existingemp.setReportingmanager(newemp.getReportingmanager());
        }
        if(newemp.getJoiningdate() !=null){
            existingemp.setJoiningdate(newemp.getJoiningdate());
        }
        if(newemp.getDesignation() !=null){
            existingemp.setDesignation(newemp.getDesignation());
        }
        if(newemp.getGender() !=null){
            existingemp.setGender(newemp.getGender());
        }
        erepo.save(existingemp);   //generate update query to perform changes in table
        return "Employee record updated successfully";
    }


//    find by first name
    public List<Employee>findbyfirstname(String firstname){
        return erepo.findByFirstname(firstname);
    }

//    find by last name
    public List<Employee>findbylastname(String lastname){
        return erepo.findByLastname(lastname);
    }

//    find by department
    public List<Employee>findbydepartment(String dept){
        return erepo.findByDepartment(dept);
    }

//    find by designation
    public List<Employee>findbydesignation(String desig){
        return erepo.findByDesignation(desig);
    }
}
