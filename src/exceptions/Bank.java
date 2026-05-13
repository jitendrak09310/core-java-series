package exceptions;

public class Bank {

	int balance = 1000;

	public void withdraw(double amount) throws InsufficientFundsException {

		try {

			if (amount > balance) {
				throw new InsufficientFundsException("Insufficient amount", amount - balance);
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		balance -= amount;

		System.out.println(balance);
	}

	public static void main(String[] args) throws InsufficientFundsException {
		Bank bank = new Bank();
		try {
			bank.withdraw(1200.0);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}
}
