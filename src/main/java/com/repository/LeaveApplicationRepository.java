package com.repository;

import com.entity.LeaveApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication, Integer> {

//    to show leaves by employee

    @Query(value = "select * from leave_application where employee_id=:empid",nativeQuery = true)
    public List<LeaveApplication> findleavesbyempid(int empid);
}
