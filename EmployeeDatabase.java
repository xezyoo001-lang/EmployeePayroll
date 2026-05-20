package com.mycompany.payrollsystem;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDatabase {
    public static ArrayList<Employee> employees = new ArrayList<>();
    public static Employee loggedInEmployee = null;
    public static double lastLoan = 0;
    public static double lastGross = 0;
    public static double lastDeductions = 0;
    public static double lastNet = 0;
    public static Payroll lastPayroll = null;
    public static List<TimeRecord> lastRecords = new ArrayList<>();
    public static java.util.ArrayList<LeaveOTRequest> requests = new ArrayList<>();
    public static java.util.ArrayList<String> notifications = new ArrayList<>();
}