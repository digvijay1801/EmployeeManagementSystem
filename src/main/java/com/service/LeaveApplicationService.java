package com.service;

import com.entity.LeaveApplication;
import com.repository.LeaveApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveApplicationService {
    @Autowired
    LeaveApplicationRepository lrepo;

//    add leaves
    public String applyforleave(LeaveApplication l){
//        l.setStatus("pending");
        lrepo.save(l);
        return "Leave applied successfully";
    }


//    find all leaves ---> for admin
    public List<LeaveApplication> findallleaves(){
        return lrepo.findAll();
    }


//    cancel leave
    public String cancelleaves(int leaveid){
        LeaveApplication existingleave = lrepo.findById(leaveid).orElse(null);
        if(existingleave == null){
            return "No matching record found for given leaveid";
        }
        else {
            lrepo.deleteById(leaveid);
            return "Leave cancel successfully";
        }
    }

//    update leave
    public String updateleave(int leaveid,LeaveApplication newleave) {
        LeaveApplication existingleave = lrepo.findById(leaveid).orElse(null);
        if (existingleave == null) {
            return "No matching record found for given leaveid";
        }
        if (newleave.getFromdate() == null && newleave.getTodate() == null && newleave.getReason() == null) {
            return "No new data provided for updation";
        }
        if (newleave.getReason() != null) {
            existingleave.setReason(newleave.getReason());
        }
        if (newleave.getFromdate() != null) {
            existingleave.setFromdate(newleave.getFromdate());
        }
        if (newleave.getTodate() != null) {
            existingleave.setTodate(newleave.getTodate());
        }
        lrepo.save(existingleave);
        return "Leave updated successfully";

    }

//    find leaves by empid
    public List<LeaveApplication>findleavesbyempid(int empid){
        return lrepo.findleavesbyempid(empid);
    }


//    update leave status
    public String updateleavestatus(int leaveid,String status){
        LeaveApplication existingleave = lrepo.findById(leaveid).orElse(null);
        if (existingleave != null) {
            existingleave.setStatus(status);
            lrepo.save(existingleave);
            return "Leave is "+status;
        }
        else{
            return "No matching record found for given leaveid";
        }
    }
}
