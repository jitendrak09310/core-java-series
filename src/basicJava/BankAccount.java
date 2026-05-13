package basicJava;

//definition of class
public class BankAccount {

	// fields

	private String accountNumber;
	private double balance;
	private String owner;

	// constructor
	public BankAccount(String accountNumber, String owner, double initialBalance) {
		this.accountNumber = accountNumber;
		this.owner = owner;
		this.balance = initialBalance;
	}

	// method(behaviour)
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
		}
	}

	public boolean withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			return true;
		}
		return false;
	}

	public double getBalance() {
		return balance;
	}

	public static void main(String[] args) {
		BankAccount accnt1 = new BankAccount("AC001", "Jitendra", 1000000);
		BankAccount accnt2 = new BankAccount("AC002", "JK", 1000);
		System.out.println(accnt2.getBalance());
		accnt2.deposit(2000);
		System.out.println(accnt2.getBalance());

		System.out.println("-------------------------------");
		System.out.println(accnt1.getBalance());
		accnt1.withdraw(1000000);

		System.out.println(accnt1.getBalance());
	}
}
