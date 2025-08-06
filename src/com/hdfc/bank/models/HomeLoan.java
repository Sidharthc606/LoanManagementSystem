package com.hdfc.bank.models;

public class HomeLoan extends Loan{

    private String propertyAddress;

    public HomeLoan(int loanId, String customerName, double loanAmount,String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress=propertyAddress;
    }

    @Override
    public void printDetails(){
        super.printDetails();
        System.out.println("Property Address: "+propertyAddress);
        applyInsurance(true);
        applyInsurance(5000.0);
    }

    @Override
    public double calculateEMI() {
        double interest = getLoanAmount()*0.9*2;
        double totalAmount = getLoanAmount()+interest;
        return totalAmount/24;
    }

    public void applyInsurance(boolean isFullCoverage) {
        System.out.println("Applying insurance with " + (isFullCoverage ? "full" : "partial") + " coverage for Home Loan.");
    }

    public void applyInsurance(double coverageAmount) {
        System.out.println("Applying insurance with coverage amount: " + coverageAmount + " for Home Loan.");
    }
}
