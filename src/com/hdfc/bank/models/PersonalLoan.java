package com.hdfc.bank.models;

public class PersonalLoan extends Loan{

    private String purpose;

    public PersonalLoan(int loanId, String customerName, double loanAmount,String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose=purpose;
    }

    @Override
    public void printDetails(){
        super.printDetails();
        System.out.println("Purpose of Loan: "+purpose);
        applyInsurance(5000.0);
        applyInsurance(false);
    }

    @Override
    public double calculateEMI() {
        double interest = getLoanAmount()*0.5*2;
        double totalAmount = getLoanAmount()+interest;
        return totalAmount/24;
    }


    public void applyInsurance(boolean isFullCoverage) {
        System.out.println("Applying insurance with " + (isFullCoverage ? "full" : "partial") + " coverage for Personal Loan.");
    }

    public void applyInsurance(double coverageAmount) {
        System.out.println("Applying insurance with coverage amount: " + coverageAmount + " for Personal Loan.");
    }

}
