package overridingDeepDive;

public class Payment {

	protected String paymentId;
	protected double amount;

	public Payment(String paymentId, double amount) {
		this.paymentId = paymentId;
		this.amount = amount;
	}

	public String processPayment() {
		return " processing payment Rs " + amount;
	}

	public void logPayment() {
		System.out.println("log : " + processPayment());
	}
}
