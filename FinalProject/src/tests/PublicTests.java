package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import farmManager.FarmManager;

class PublicTests {

	@Test
	void allAroundTest() {
		FarmManager f = new FarmManager();
		f.addCustomer("John", 0, 0, 12.50);
		f.addFarmhand("Jake", 5, 5, 0);
		f.addChicken("Jockey", 3);
		f.addCow("Betsy", 3);
		System.out.println(f.getAllAnimalInfo());
		System.out.println(f.getAllPeopleInfo());
		f.collectGoods("Jake", "Betsy");
		System.out.println(f.getAllAnimalInfo());
		System.out.println(f.getAllPeopleInfo());
		f.sellGoods("Jake", "John", 3, 3);
		System.out.println(f.getAllPeopleInfo());
	}
	void debtTest() {
		FarmManager f = new FarmManager();
		f.addCustomer("John", 0, 0, 12.50);
		f.addFarmhand("Jake", 5, 5, 0);
		f.addCow("Betsy", 300);
		f.collectGoods("Jake", "Betsy");
		f.sellGoods("Jake", "John", 300, 0);
		System.out.println(f.getAllPeopleInfo());
	}

}
