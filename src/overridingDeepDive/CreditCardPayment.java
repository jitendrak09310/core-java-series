package overridingDeepDive;

public class CreditCardPayment extends Payment {
	private String cardNumber;

	public CreditCardPayment(String paymentId, double amount, String cardNumber) {
		super(paymentId, amount);
		this.cardNumber = cardNumber;

	}

	@Override
	public String processPayment() {
		return "Debiting Rs : " + amount + " from card ending with " + cardNumber.substring(cardNumber.length() - 4);
	}

}
