package farmManager;

import java.util.ArrayList;

public class Person {
	private String name;
	private int eggs;
	private int milkBottles;
	private double money;
	public Person(String name, int eggs, int milkBottles, double money) {
		if(name!=null&&!(name.isBlank())) {
			this.name=name;
			this.eggs=eggs;
			this.milkBottles=milkBottles;
			this.money=money;
		}else {
			throw new IllegalArgumentException("Invalid String parameter");
		}
	}
	public String getName() {
		String s = this.name;
		return s;
	}
	public int getEggs() {
		int i = this.eggs;
		return i;
	}
	public int getMilk() {
		int i = this.milkBottles;
		return i;
	}
	public double getMoney() {
		double d=this.getMoney();
		return d;
	}
	public void addEggs(int i) {
		eggs+=i;
	}
	public void addMilk(int i) {
		milkBottles+=i;
	}
	public void addCash(double d) {
		money+=d;
	}
	public String toString() {
		return name + " has " + eggs + " eggs and " + milkBottles + " bottles of milk";
	}
}
