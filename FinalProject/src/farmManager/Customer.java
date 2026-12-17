package farmManager;

public class Customer extends Person {
	public Customer (String name, int eggs, int milkBottles, double money) {
		super(name, eggs, milkBottles, money);
	}
	public String toString() {
		if(super.getMoney()>=0) {
			return "Customer " + super.toString() + " in their basket, and " + super.getMoney() + " dollars left.";
		}else {
			return "Customer " + super.toString() + " in their basket, and  is " + super.getMoney() + " dollars in debt to the farm! Yikes!";
		}
	}
}
