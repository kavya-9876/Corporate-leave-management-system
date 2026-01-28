package com.company.leavemanagement.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.company.leavemanagement.entity.LeaveRequest;
import com.company.leavemanagement.enums.LeaveStatus;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> {
    List<LeaveRequest> findByTlIdAndStatus(Integer tlId, LeaveStatus status);
    List<LeaveRequest> findByEmpId(Integer empId);
}
