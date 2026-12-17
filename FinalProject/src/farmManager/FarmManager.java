package farmManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
//Most of this project was rehashed from the Media Rental Manager project, 
//with the file reading method being a rehash from the Photo Manager project. 
//Meaningful changes will have lengthier comments documenting their changes.
public class FarmManager {
	private ArrayList<Animal> animalList;
	private ArrayList<Person> peopleList;
	public FarmManager() {
		animalList=new ArrayList<>();
		peopleList=new ArrayList<>();
	}
	//adds a customer
	public void addCustomer(String name, int eggs, int milk, double money) {
		peopleList.add(new Customer(name, eggs, milk, money));
	}
	//adds a farmhand
	public void addFarmhand(String name, int eggs, int milk, double money) {
		peopleList.add(new Farmhand(name, eggs, milk, money));
	}
	//adds a  movie and automatically sorts
	public void addCow(String name, int milk) {
		animalList.add(new Cow(name, milk));
	}

	//adds an album and automatically sorts
	public void addChicken(String name, int eggs) {
		animalList.add(new Chicken(name, eggs));
	}
	
	//prints out info of customers and farmhands
	public String getAllPeopleInfo() {
		String pList="***** Farm Folk Information *****\n";
		for(Person p: peopleList) {
			pList+=p;
			pList+="\n";
		}
		return pList;
	}
	//prints out animal info
	public String getAllAnimalInfo() {
		String aList="***** Animal Information *****\n";
		for(Animal a: animalList) {
			aList+=a;
			aList+="\n";
		}
		return aList;
	}

	//allows a targeted farmhand to collect goods from a specific animal
	public boolean collectGoods(String farmhandName, String animalName) {
		for(Person p:peopleList) {
			if(p.getName().equals(farmhandName)) {
				if(p.getClass()==Farmhand.class) {
					for(int i=0;i<animalList.size();i++){
						if(animalList.get(i).getName().equals(animalName)) {
							Farmhand s=(Farmhand) p;
							animalList.get(i).collectGoods(s);
							return true;
						}
					}
				}
			}
		}
		return false;
	}

	//allows a targeted farmhand to sell to a specific customer
	public boolean sellGoods(String farmhandName, String customerName, int milkOrder, int eggOrder) {
		for(Person p:peopleList) {
			if(p.getName().equals(farmhandName)) {
				if(p.getClass()==Farmhand.class) {
					for(Person c:peopleList){
						if(c.getClass()==Customer.class) {
							for(int i=p.getEggs();c.getEggs()==eggOrder;i--) {
								if(i==0&&c.getEggs()<eggOrder) {
									return false;
								}else {
									p.addEggs(-1);
									p.addCash(.10);
									c.addEggs(1);
									c.addCash(-.10);
								}
							}for(int i=p.getMilk();c.getMilk()==milkOrder;i--) {
								if(i==0&&c.getMilk()<milkOrder) {
									return false;
								}else {
									p.addMilk(-1);
									p.addCash(1.25);
									c.addMilk(1);
									p.addCash(-1.25);
								}
							}
						return true;
						}
					}
				}
			}
		}
	return false;
	}
	//Loads a pre-existing list of farmhands
	public boolean loadFarmhands(String filename) {
			try(Scanner s=new Scanner(new File(filename))){
				if(filename!=null) {
					while(s.hasNextLine()) {
						String fList=s.nextLine();
						String[] parsed=fList.split(" ");
						this.addFarmhand(parsed[0],Integer.parseInt(parsed[1]),Integer.parseInt(parsed[2]),Double.parseDouble(parsed[3]));
					}
					s.close();
					return true;
				}else {
					s.close();
					return false;
				}
			}catch (FileNotFoundException e) {
				System.err.println("File not found");
				return false;
			}
		}


}
