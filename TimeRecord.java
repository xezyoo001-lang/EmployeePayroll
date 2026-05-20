package com.mycompany.payrollsystem;

public class TimeRecord {

    private int day;

    // INPUTS
    private double timeIn;
    private double timeOut;
    private boolean isHoliday;
    private boolean isAbsent;

    // COMPUTED VALUES
    private double hoursWorked;
    private double tardinessHours;
    private double overtimeHours;

    public TimeRecord(int day,
            double timeIn,
            double timeOut,
            boolean isHoliday,
            boolean isAbsent) {

        this.day = day;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.isHoliday = isHoliday;
        this.isAbsent = isAbsent;

        if (isAbsent) {
            this.hoursWorked = 0;
            this.tardinessHours = 0;
            this.overtimeHours = 0;
        } else {
            computeTimeValues();
        }
    }

    // CORE LOGIC
    private void computeTimeValues() {

        // SAFETY CHECK: invalid or empty shift
        if (timeOut <= timeIn || timeIn <= 0 || timeOut <= 0) {
            this.hoursWorked = 0;
            this.tardinessHours = 0;
            this.overtimeHours = 0;
            return;
        }

        // BASIC HOURS
        this.hoursWorked = timeOut - timeIn;

        // TARDINESS (late after 8:00 AM)
        this.tardinessHours = Math.max(0, timeIn - 8.0);

        // OVERTIME (after 5:00 PM)
        this.overtimeHours = Math.max(0, timeOut - 17.0);
    }

    // GETTERINGS
    public int getDay() {
        return day;
    }

    public boolean isHoliday() {
        return isHoliday;
    }

    public boolean isAbsent() {
        return isAbsent;
    }

    public double getTimeIn() {
        return timeIn;
    }

    public double getTimeOut() {
        return timeOut;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getTardinessHours() {
        return tardinessHours;
    }

    public double getOvertimeHours() {
        return overtimeHours;
    }
}