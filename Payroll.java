package com.mycompany.payrollsystem;

import java.util.List;

public class Payroll {

    private double sss;
    private double philhealth;
    private double pagibig;
    private double tax;
    private double tardinessDeduction;

    public double computeGrossPay(Employee emp, List<TimeRecord> records) {

        double hourlyRate;

        if (emp.getEmployeeType().equals("Part-time")) {
            hourlyRate = emp.getBasicSalary(); // already hourly
        } else {
            hourlyRate = emp.getBasicSalary() / 22 / 8;
        }
        double grossPay = 0;

        for (TimeRecord r : records) {

            if (r.isAbsent())
                continue;

            double dailyPay = 0;

            // HOLIDAYZ
            if (r.isHoliday()) {

                if (r.getHoursWorked() == 0) {
                    // Paid holiday (free money)
                    dailyPay = hourlyRate * 8;
                } else {
                    // Worked on holiday (locked in)
                    dailyPay = r.getHoursWorked() * hourlyRate * 2;

                    // Holiday OT
                    double otPay = r.getOvertimeHours() * hourlyRate * 1.5;
                    dailyPay += otPay;
                }

            } else {

                // Regular day pay
                dailyPay = r.getHoursWorked() * hourlyRate;

                // Regular OT
                double otPay = r.getOvertimeHours() * hourlyRate * 1.25;
                dailyPay += otPay;
            }

            grossPay += dailyPay;
        }

        return grossPay;
    }

    // DEDUCTIONS COMPUTATION
    public double computeDeductions(Employee emp, List<TimeRecord> records) {
        double hourlyRate = emp.getBasicSalary() / 22 / 8;
        tardinessDeduction = 0;

        for (TimeRecord r : records) {
            tardinessDeduction += r.getTardinessHours() * hourlyRate;
        }

        double grossPay = computeGrossPay(emp, records);

        if (grossPay <= 0) {
            sss = 0;
            philhealth = 0;
            pagibig = 0;
            tax = 0;
            return tardinessDeduction;
        }

        sss = computeSSS(grossPay);
        philhealth = computePhilHealth(grossPay);
        pagibig = computePagibig(grossPay);
        tax = computeTax(grossPay);

        return tardinessDeduction + sss + philhealth + pagibig + tax;
    }

    // NET PAY
    public double computeNetPay(double grossPay, double deductions) {
        return grossPay - deductions;
    }

    // GETTERS
    public double getSSS() {
        return sss;
    }

    public double getPhilHealth() {
        return philhealth;
    }

    public double getPagibig() {
        return pagibig;
    }

    public double getTax() {
        return tax;
    }

    public double getTardinessDeduction() {
        return tardinessDeduction;
    }

    // PH CONTRIBUTION TABLS
    private double computeSSS(double salary) {
        if (salary <= 3250)
            return 135;
        else if (salary <= 3750)
            return 157.5;
        else if (salary <= 4250)
            return 180;
        else if (salary <= 4750)
            return 202.5;
        else if (salary <= 5250)
            return 225;
        else if (salary <= 5750)
            return 247.5;
        else if (salary <= 6250)
            return 270;
        else if (salary <= 6750)
            return 292.5;
        else if (salary <= 7250)
            return 315;
        else if (salary <= 7750)
            return 337.5;
        else if (salary <= 8250)
            return 360;
        else if (salary <= 8750)
            return 382.5;
        else if (salary <= 9250)
            return 405;
        else if (salary <= 9750)
            return 427.5;
        else if (salary <= 10250)
            return 450;
        else if (salary <= 10750)
            return 472.5;
        else if (salary <= 11250)
            return 495;
        else if (salary <= 11750)
            return 517.5;
        else if (salary <= 12250)
            return 540;
        else if (salary <= 12750)
            return 562.5;
        else if (salary <= 13250)
            return 585;
        else if (salary <= 13750)
            return 607.5;
        else if (salary <= 14250)
            return 630;
        else if (salary <= 14750)
            return 652.5;
        else if (salary <= 15250)
            return 675;
        else if (salary <= 15750)
            return 697.5;
        else if (salary <= 16250)
            return 720;
        else if (salary <= 16750)
            return 742.5;
        else if (salary <= 17250)
            return 765;
        else if (salary <= 17750)
            return 787.5;
        else if (salary <= 18250)
            return 810;
        else if (salary <= 18750)
            return 832.5;
        else if (salary <= 19250)
            return 855;
        else if (salary <= 19750)
            return 877.5;
        else
            return 900;
    }

    private double computePhilHealth(double salary) {
        double rate = 0.04;
        return (salary * rate) / 2; // employee share
    }

    private double computePagibig(double salary) {
        double contribution = salary * 0.02;
        return Math.min(contribution, 100);
    }

    private double computeTax(double salary) {
        if (salary <= 20833) {
            return 0;
        } else if (salary <= 33333) {
            return (salary - 20833) * 0.20;
        } else if (salary <= 66667) {
            return 2500 + (salary - 33333) * 0.25;
        } else {
            return 10833 + (salary - 66667) * 0.30;
        }
    }
}