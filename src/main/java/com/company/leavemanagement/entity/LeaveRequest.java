package com.company.leavemanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.company.leavemanagement.enums.LeaveStatus;
import com.company.leavemanagement.enums.LeaveType;

@Entity
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer leaveId;

    private Integer empId;
    private Integer tlId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer days;

    @Enumerated(EnumType.STRING)
    private LeaveType type;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status;

    public Integer getLeaveId() { return leaveId; }
    public void setLeaveId(Integer leaveId) { this.leaveId = leaveId; }

    public Integer getEmpId() { return empId; }
    public void setEmpId(Integer empId) { this.empId = empId; }

    public Integer getTlId() { return tlId; }
    public void setTlId(Integer tlId) { this.tlId = tlId; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Integer getDays() { return days; }
    public void setDays(Integer days) { this.days = days; }

    public LeaveType getType() { return type; }
    public void setType(LeaveType type) { this.type = type; }

    public LeaveStatus getStatus() { return status; }
    public void setStatus(LeaveStatus status) { this.status = status; }
}

