package com.hdfc.bank.main;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.services.LoanService;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Loan homeLoan = new HomeLoan(101,"Sidharth",6000.0,"Mumbai");
        Loan personalLoan = new PersonalLoan(102,"Arjun",5000,"Higher Studies");

        ArrayList<Loan> loans = new ArrayList<>();
        loans.add(homeLoan);
        loans.add(personalLoan);
        LoanService loanService=new LoanService();

        for(int i=0;i< loans.size();i++){
            loanService.printEMIetails(loans.get(i));
        }

    }
}