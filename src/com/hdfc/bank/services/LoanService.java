package com.hdfc.bank.services;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;

public class LoanService {

    public void printEMIetails(Loan loan){

        if (loan instanceof HomeLoan){
            HomeLoan homeLoan = (HomeLoan) loan;
            homeLoan.printDetails();
        } else if (loan instanceof PersonalLoan) {
            PersonalLoan personalLoan =(PersonalLoan) loan;
            personalLoan.printDetails();
        }

    }
}
