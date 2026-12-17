package farmManager;

public class Farmhand extends Person {
	public Farmhand (String name, int eggs, int milkBottles, double money) {
		super(name, eggs, milkBottles, money);
	}
	public String toString() {
		return "Farmhand " + super.toString() + " for sale, and has made " + super.getMoney() + " dollars.";
	}
}
