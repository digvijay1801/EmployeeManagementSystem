package com.controller;

import com.entity.LeaveApplication;
import com.service.LeaveApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class LeaveApplicationController {

    @Autowired
    LeaveApplicationService service;

//    {
//        "firstname":"meena",
//            "lastname":"patil",
//            "fromdate":"2026-06-27",
//            "todate":"2026-06-29",
//            "reason":"Health issue",
//            "employee":{"empid":3}
//    }
    @PostMapping("/applyforleave")
    public String applyforleave(@RequestBody LeaveApplication l) {
       return service.applyforleave(l);
    }

    @GetMapping("/findallleaves")
    public List<LeaveApplication> findallleaves(){
        return service.findallleaves();
    }

    @DeleteMapping("/cancelleaves")
    public String cancelleaves(@RequestParam int leaveid){
        return service.cancelleaves(leaveid);
    }

    @PutMapping("/updateleaves")
    public String updateleaves(  @RequestParam int leaveid, @RequestBody LeaveApplication newleave){
        return service.updateleave(leaveid,newleave);
    }

    @GetMapping("/findleavesbyempid")
    public List<LeaveApplication> findleavesbyempid(@RequestParam int empid){
        return service.findleavesbyempid(empid);
    }

    @PutMapping("/updateleavestatus")
    public String updateleavestatus(@RequestParam int leaveid, @RequestParam String status){
        return service.updateleavestatus(leaveid,status);
    }
}
