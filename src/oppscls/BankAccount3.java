package oppscls;

public class BankAccount3 {
	//private instance variables
	private String accountNumber;
	private  double balance;
	//Getter method for accountNumber
	public String getAccountNumber() {
		return accountNumber;
	}
	//setter method for accountNumber
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	//Getter method for accountNumber
	public double getbalance() {
		
		return balance;
	}
	//setter method for balance
	public void setbalance(double balance) {
		this.balance = balance;
	}
	//main method for testing the class
	public static void main(String[] args) {
		BankAccount3 account = new BankAccount3();
		//using setter method to set values
		account.setAccountNumber("123456789");
		account.setbalance(1500.50);
		//using getter method to access and print values
		System.out.println("Account Number: " + account.getAccountNumber());
		System.out.println("Balance: " + account.getbalance());
	}
	

}
