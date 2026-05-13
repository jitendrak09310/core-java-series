package overridingDeepDive;

public class PayPalPayment extends Payment {

	private String email;

	public PayPalPayment(String paymentId, double amount, String email) {
		super(paymentId, amount);
		this.email = email;
	}

	@Override
	public String processPayment() {
		return " Debiting from " + email + "paypal account Rs " + amount;
	}

	public static void main(String[] args) {
		CreditCardPayment creditCardPayment = new CreditCardPayment("123", 1000, "457895413136");
		PayPalPayment payPalPayment = new PayPalPayment("456", 564.50, "jk@gmail.com ");

		creditCardPayment.logPayment();
		payPalPayment.logPayment();

	}
}
