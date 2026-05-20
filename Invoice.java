package CMPS.src;

import java.util.Date;

public class Invoice {
    private double usageLimit;
    private double currentSpending;
    private Date lastDayToPay;
    private long thirtyDays = 30 * 24 * 60 * 60 * 1000;

    public Invoice(double usageLimit, Date lastDayToPay){
        this.usageLimit = usageLimit;
        this.currentSpending = 0.0;      
        this.lastDayToPay = lastDayToPay;

        lastDayToPay = new Date(lastDayToPay.getTime() + thirtyDays);

    }

    public boolean isLimitExceeded(double amount){
        if((currentSpending + amount) > usageLimit)
            return true;
        else 
            return false;       
    }

    public void addCost(double amount) {
        if(isLimitExceeded(amount))
            System.out.println("We cannot add costs due to your limits. Limit exceeded!");
        else 
            currentSpending += amount;
    }

    public void pay(double amount) {
        if(amount == currentSpending){
            currentSpending = 0.0;
            lastDayToPay = new Date(lastDayToPay.getTime() + thirtyDays);
            System.out.println("Invoice succesfully paid! New payment date: " + lastDayToPay);
        } else if (amount < currentSpending){
            currentSpending -= amount;
            System.out.println("Invoice partially paid. New amount: " + currentSpending);
        } else {
            System.out.println("Payment exceeds current spending. Please pay the correct amount.");
        }
    }

    public boolean isPaid() {
        Date today = new Date();
        return !(today.after(lastDayToPay) && currentSpending > 0);
    }

    public void changeUsageLimit(double amount) {
        this.usageLimit = amount;
        System.out.println("Usage limit changed to " + amount);
    }

    public void setUsageLimit(double usageLimit) {this.usageLimit = usageLimit;}

    public double getUsageLimit() {return usageLimit;}

    public double getCurrentSpending() {return currentSpending;}

    public Date getLastDayToPay() {return lastDayToPay;}
}
