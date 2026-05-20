package com.mycompany.payrollsystem;

import java.util.ArrayList;

public class Employee {
    private String EmployeeId;
    private String EmployeeName;
    private String Employeetype;
    private double BasicSalary;
    private String CutoffPeriod;
    private int leaveBalance;
    private ArrayList<TimeRecord> TimeRecords;
    private String password;

    public Employee(String EmployeeId, String EmployeeName, String Employeetype,
            double BasicSalary, String EmployeeCutoff, String password) {
        this.EmployeeId = EmployeeId;
        this.EmployeeName = EmployeeName;
        this.Employeetype = Employeetype;
        this.BasicSalary = BasicSalary;
        this.CutoffPeriod = EmployeeCutoff;
        this.password = password;
        this.TimeRecords = new ArrayList<>();
        if (Employeetype.equals("Regular") || Employeetype.equals("Probationary")) {
            this.leaveBalance = 5;
        } else {
            this.leaveBalance = 0;
        }
    }

    public Employee(String EmployeeId, String EmployeeName, String Employeetype,
            double BasicSalary, String EmployeeCutoff, int leaveBalance) {

        this.EmployeeId = EmployeeId;
        this.EmployeeName = EmployeeName;
        this.Employeetype = Employeetype;
        this.BasicSalary = BasicSalary;
        this.CutoffPeriod = EmployeeCutoff;
        this.leaveBalance = leaveBalance;
    }

    public void addTimeRecord(TimeRecord record) {
        TimeRecords.add(record);
    }

    public void useLeave() {
        if (leaveBalance > 0) {
            leaveBalance--;
        }
    }

    // GETTINGs
    public String getEmployeeId() {
        return EmployeeId;
    }

    public String getEmployeeName() {
        return EmployeeName;
    }

    public String getEmployeeType() {
        return Employeetype;
    }

    public double getBasicSalary() {
        return BasicSalary;
    }

    public String getCutoffPeriod() {
        return CutoffPeriod;
    }

    public ArrayList<TimeRecord> getTimeRecords() {
        return TimeRecords;
    }

    public int getLeaveBalance() {
        return leaveBalance;
    }

    public String getPassword() {
        return password;
    }
}
