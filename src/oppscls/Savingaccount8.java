package oppscls;

public class Savingaccount8 {
	// Abstract class BankAccount
	abstract class BankAccount {
	    // Abstract methods to be implemented by subclasses
	    public abstract void deposit(double amount);
	    public abstract void withdraw(double amount);
	}

	// Subclass for SavingsAccount
	class SavingsAccount extends BankAccount {
	    private double balance;

	    public SavingsAccount(double initialBalance) {
	        this.balance = initialBalance;
	    }

	    @Override
	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Deposit successful. Current Savings Account balance: " + balance);
	        } else {
	            System.out.println("Invalid deposit amount.");
	        }
	    }

	    @Override
	    public void withdraw(double amount) {
	        if (amount > 0 && balance >= amount) {
	            balance -= amount;
	            System.out.println("Withdrawal successful. Current Savings Account balance: " + balance);
	        } else {
	            System.out.println("Invalid withdrawal amount or insufficient balance.");
	        }
	    }
	}

	// Subclass for CurrentAccount
	class CurrentAccount extends BankAccount {
	    private double balance;

	    public CurrentAccount(double initialBalance) {
	        this.balance = initialBalance;
	    }

	    @Override
	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Deposit successful. Current Current Account balance: " + balance);
	        } else {
	            System.out.println("Invalid deposit amount.");
	        }
	    }

	    @Override
	    public void withdraw(double amount) {
	        if (amount > 0 && balance >= amount) {
	            balance -= amount;
	            System.out.println("Withdrawal successful. Current Current Account balance: " + balance);
	        } else {
	            System.out.println("Invalid withdrawal amount or insufficient balance.");
	        }
	    }
	}

	// Main class to demonstrate the program
	public class BankAccountTest {
	    public static void main(String[] args) {
	        // Create a SavingsAccount object
	        SavingsAccount mySavings = new SavingsAccount(1000.0);
	        System.out.println("Savings Account created with initial balance: 1000.0");
	        mySavings.deposit(500.0);
	        mySavings.withdraw(200.0);
	        mySavings.withdraw(1500.0); // This should fail due to insufficient balance

	        System.out.println("\n-------------------------------\n");

	        // Create a CurrentAccount object
	        CurrentAccount myCurrent = new CurrentAccount(5000.0);
	        System.out.println("Current Account created with initial balance: 5000.0");
	        myCurrent.deposit(1000.0);
	        myCurrent.withdraw(6000.0);
	        myCurrent.withdraw(500.0);
	    }
	}

}
