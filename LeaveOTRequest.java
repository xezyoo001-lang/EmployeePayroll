package com.mycompany.payrollsystem;

public class LeaveOTRequest {
    public enum Type {
        LEAVE, OVERTIME
    }

    public enum Status {
        PENDING, APPROVED, REJECTED
    }

    private String employeeId;
    private String employeeName;
    private Type type;
    private String startDate;
    private String endDate;
    private double estimatedHours;
    private String reason;
    private Status status;

    public LeaveOTRequest(String employeeId, String employeeName, Type type,
            String startDate, String endDate, double estimatedHours, String reason) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.estimatedHours = estimatedHours;
        this.reason = reason;
        this.status = Status.PENDING;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public Type getType() {
        return type;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public double getEstimatedHours() {
        return estimatedHours;
    }

    public String getReason() {
        return reason;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}