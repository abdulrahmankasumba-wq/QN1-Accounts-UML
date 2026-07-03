package com.communitybank;


public class CurrentAccount extends Account {
    /** The maximum overdraft limit allowed (should be a positive value). */
    private double overdraft;

   
    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }

        if (this.balance + this.overdraft >= amount) {
            this.balance -= amount;
            System.out.printf("Withdrew $%.2f from Current Account %s. New Balance: $%.2f%n", amount, this.accountNo, this.balance);
            return true;
        } else {
            System.out.printf("Withdrawal failed for Current Account %s: Overdraft limit exceeded. Balance: $%.2f, Overdraft: $%.2f, Requested: $%.2f%n", 
                    this.accountNo, this.balance, this.overdraft, amount);
            return false;
        }
    }

    
    @Override
    public String generateStatement() {
        return String.format("%s%nAccount Type:   Current%nOverdraft Limit: $%.2f", 
                super.generateStatement(), this.overdraft);
    }
}
