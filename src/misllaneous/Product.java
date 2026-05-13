package misllaneous;

import java.util.Objects;

public class Product {

	private String sku;
	private String name;
	private double price;

	public Product(String sku, String name, double price) {
		super();
		this.sku = sku;
		this.name = name;
		this.price = price;
	}

// when the values are equal then we have to make sure we override the hashcode -- why --> because two equal values will always have the same hashcode
	// but hashcode can be same for two different values.
	// equals methods -- override this to make the the equality of object.
	@Override
	public int hashCode() {
		return Objects.hash(name, price, sku);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(name, other.name)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price)
				&& Objects.equals(sku, other.sku);
	}

//better readability..
	@Override
	public String toString() {
		return "Product [sku=" + sku + ", name=" + name + ", price=" + price + "]";
	}

// override clone for deep copy ( it must implement the Cloneable)
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}
