package com.communitybank;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== Community Bank Account Management System Demo ===");
        System.out.println();

        
        System.out.println("--- 1. Creating Customer ---");
        Customer customer = new Customer("Jane Doe");
        System.out.println();

       
        System.out.println("--- 2. Creating SavingsAccount ---");
        // SavingsAccount: opening balance = $1000.0, interest rate = 3.5% (0.035)
        SavingsAccount savings = new SavingsAccount("SAV-10023", 1000.0, 0.035);
        System.out.println();

        
        System.out.println("--- 3. Creating CurrentAccount ---");
        // CurrentAccount: opening balance = $500.0, overdraft limit = $200.0
        CurrentAccount current = new CurrentAccount("CUR-50089", 500.0, 200.0);
        System.out.println();

        
        System.out.println("--- 4. Adding Accounts to Customer ---");
        customer.addAccount(savings);
        customer.addAccount(current);
        System.out.println();

        
        System.out.println("--- 5. Depositing Money ---");
        savings.deposit(250.00); // SAV: 1000 -> 1250
        current.deposit(150.00); // CUR: 500 -> 650
        System.out.println();

        
        System.out.println("--- 6. Performing Withdrawals ---");
        
        
        System.out.println("[Savings Account - Try Withdraw $400]");
        savings.withdraw(400.0); // Should succeed (1250 - 400 = 850)
        
        
        System.out.println("[Savings Account - Try Withdraw $1000]");
        savings.withdraw(1000.0); // Should fail (850 < 1000)
        
        
        System.out.println("[Current Account - Try Withdraw $300]");
        current.withdraw(300.0); // Should succeed (650 - 300 = 350)
        
        
        System.out.println("[Current Account - Try Withdraw $500]");
        current.withdraw(500.0); // Should succeed using overdraft (350 - 500 = -150, which is >= -200 overdraft limit)
        
        
        System.out.println("[Current Account - Try Withdraw $100]");
        current.withdraw(100.0); // Should fail (-150 + 200 = 50 limit remaining; 100 requested > 50)
        System.out.println();

        
        System.out.println("--- 7. Applying Interest to SavingsAccount ---");
        savings.addInterest(); // Interest rate 3.5% on balance 850 (850 * 0.035 = 29.75; new balance = 879.75)
        System.out.println();

        
        System.out.println("--- 8. Printing Account Statements & Customer's Total Worth ---");
        customer.printAllStatements();
    }
}
