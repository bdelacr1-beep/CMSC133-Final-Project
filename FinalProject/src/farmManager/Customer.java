package farmManager;

public class Customer extends Person {
	public Customer (String name, int eggs, int milkBottles, double money) {
		super(name, eggs, milkBottles, money);
	}
	public String toString() {
		return "Customer " + super.toString() + " in their basket, and " + super.getMoney() + "dollars left.";
	}
}
