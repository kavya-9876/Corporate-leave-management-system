package com.company.leavemanagement.exception;
public class LeaveAlreadyProcessedException extends RuntimeException {
    public LeaveAlreadyProcessedException(String message) {
        super(message);
    }
}
