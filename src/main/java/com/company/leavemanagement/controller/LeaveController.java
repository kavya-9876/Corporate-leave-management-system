package com.company.leavemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.company.leavemanagement.entity.LeaveRequest;
import com.company.leavemanagement.service.LeaveService;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    // Employee applies leave
    @PostMapping("/apply")
    public LeaveRequest applyLeave(@RequestBody LeaveRequest request) {
        return leaveService.applyLeave(request);
    }

    // TL views pending leaves
    @GetMapping("/pending/{tlId}")
    public List<LeaveRequest> pendingForTL(@PathVariable Integer tlId) {
        return leaveService.getPendingLeavesForTL(tlId);
    }

    // Approve leave
    @PutMapping("/approve/{leaveId}")
    public LeaveRequest approve(@PathVariable Integer leaveId) {
        return leaveService.approveLeave(leaveId);
    }

    // Reject leave
    @PutMapping("/reject/{leaveId}")
    public LeaveRequest reject(@PathVariable Integer leaveId) {
        return leaveService.rejectLeave(leaveId);
    }

    // Employee leave history
    @GetMapping("/employee/{empId}")
    public List<LeaveRequest> leavesByEmployee(@PathVariable Integer empId) {
        return leaveService.getLeavesByEmployee(empId);
    }
}
