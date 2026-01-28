package com.company.leavemanagement.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.leavemanagement.entity.Employee;
import com.company.leavemanagement.entity.LeaveRequest;
import com.company.leavemanagement.enums.LeaveStatus;
import com.company.leavemanagement.exception.EmployeeNotFoundException;
import com.company.leavemanagement.exception.InsufficientLeaveBalanceException;
import com.company.leavemanagement.exception.LeaveAlreadyProcessedException;
import com.company.leavemanagement.exception.LeaveNotFoundException;
import com.company.leavemanagement.exception.LeaveValidationException;
import com.company.leavemanagement.repository.EmployeeRepository;
import com.company.leavemanagement.repository.LeaveRequestRepository;

@Service
public class LeaveService {

    @Autowired
    private LeaveRequestRepository leaveRepo;

    @Autowired
    private EmployeeRepository empRepo;

   
    public LeaveRequest applyLeave(LeaveRequest request) {

        LocalDate start = request.getStartDate();
        LocalDate end = request.getEndDate();

        // Month validation (current or next month only)
        YearMonth currentMonth = YearMonth.now();
        YearMonth nextMonth = currentMonth.plusMonths(1);
        YearMonth leaveMonth = YearMonth.from(start);

        if (!(leaveMonth.equals(currentMonth) || leaveMonth.equals(nextMonth))) {
            throw new LeaveValidationException(
                    "Leave can be applied only for current or next month");
        }

        
        long workingDays = start.datesUntil(end.plusDays(1))
                .filter(d -> d.getDayOfWeek() != DayOfWeek.SATURDAY
                        && d.getDayOfWeek() != DayOfWeek.SUNDAY)
                .count();

        if (workingDays == 0) {
            throw new LeaveValidationException(
                    "It is weekend only, no need to apply leave");
        }

        request.setDays((int) workingDays);
        request.setStatus(LeaveStatus.PENDING);

        return leaveRepo.save(request);
    }

    
    public List<LeaveRequest> getPendingLeavesForTL(Integer tlId) {
        return leaveRepo.findByTlIdAndStatus(tlId, LeaveStatus.PENDING);
    }

    // ================= APPROVE LEAVE =================
    @Transactional
    public LeaveRequest approveLeave(Integer leaveId) {

        LeaveRequest request = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new LeaveNotFoundException("Leave not found"));

        if (request.getStatus() != LeaveStatus.PENDING) {
            throw new LeaveAlreadyProcessedException("Leave already processed");
        }

        Employee emp = empRepo.findById(request.getEmpId())
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        if (emp.getLeaveBalance() < request.getDays()) {
            throw new InsufficientLeaveBalanceException("Insufficient leave balance");
        }

        emp.setLeaveBalance(emp.getLeaveBalance() - request.getDays());
        empRepo.save(emp);

        request.setStatus(LeaveStatus.APPROVED);
        return leaveRepo.save(request);
    }

    
    @Transactional
    public LeaveRequest rejectLeave(Integer leaveId) {

        LeaveRequest request = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new LeaveNotFoundException("Leave not found"));

        if (request.getStatus() != LeaveStatus.PENDING) {
            throw new LeaveAlreadyProcessedException("Leave already processed");
        }

        request.setStatus(LeaveStatus.REJECTED);
        return leaveRepo.save(request);
    }

   
    public List<LeaveRequest> getLeavesByEmployee(Integer empId) {
        return leaveRepo.findByEmpId(empId);
    }
}
