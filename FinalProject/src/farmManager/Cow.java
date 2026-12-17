package farmManager;

public class Cow implements Animal {
	private String name;
	private int milk;
	public Cow (String name, int milk) {
		this.name=name;
		this.milk=milk;
	}
	public String getName() {
		// TODO Auto-generated method stub
		String s=name;
		return s;
	}
	public int getGoods() {
		// TODO Auto-generated method stub
		int i=milk;
		return i;
	}
	public void setGoods(int i) {
		milk+=i;
	}
	 public boolean collectGoods(Farmhand f) {
		 if(milk==0) {
			 return true;
		 }else{
			 setGoods(-1);
			 f.addMilk(1);
			 return collectGoods(f);
		 }
	 }
	 public String toString() {
			return name + " can be milked for " + milk + " bottles of milk!";
		}
}
