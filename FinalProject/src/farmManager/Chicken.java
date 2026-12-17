package farmManager;

public class Chicken implements Animal {
	private String name;
	private int eggs;
	public Chicken (String name, int eggs) {
		this.name=name;
		this.eggs=eggs;
	}
	public String getName() {
		// TODO Auto-generated method stub
		String s=name;
		return s;
	}
	public int getGoods() {
		// TODO Auto-generated method stub
		int i=eggs;
		return i;
	}
	public void setGoods(int i) {
		eggs+=i;
	}
	public boolean collectGoods(Farmhand f) {
		 if(eggs==0) {
			 return true;
		 }else{
			 setGoods(-1);
			 f.addEggs(1);
			 return collectGoods(f);
		 }
	 }
}
