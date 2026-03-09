package model;

/**
 * Model: Representation of business logic data.
 * No file loading or logic here. This object carries the calculated 
 * results from the Service layer to the UI.
 */
public class PeriodSummary {
    private double totalHours;
    private double grossSalary;
    private double sss;
    private double philhealth;
    private double pagibig;
    private double tax;
    private double netSalary;

    // Constructor to initialize all fields at once (called by the Service)
    public PeriodSummary(double totalHours, double grossSalary, double sss, 
                         double philhealth, double pagibig, double tax, double netSalary) {
        this.totalHours = totalHours;
        this.grossSalary = grossSalary;
        this.sss = sss;
        this.philhealth = philhealth;
        this.pagibig = pagibig;
        this.tax = tax;
        this.netSalary = netSalary;
    }

    // --- Getters (Used by UI to display "Ichura") ---

    public double getTotalHours() {
        return totalHours;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getSss() {
        return sss;
    }

    public double getPhilhealth() {
        return philhealth;
    }

    public double getPagibig() {
        return pagibig;
    }

    public double getTax() {
        return tax;
    }

    public double getNetSalary() {
        return netSalary;
    }

    // --- Setters (Standard model compliance) ---

    public void setTotalHours(double totalHours) {
        this.totalHours = totalHours;
    }

    public void setGrossSalary(double grossSalary) {
        this.grossSalary = grossSalary;
    }

    public void setSss(double sss) {
        this.sss = sss;
    }

    public void setPhilhealth(double philhealth) {
        this.philhealth = philhealth;
    }

    public void setPagibig(double pagibig) {
        this.pagibig = pagibig;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }
}