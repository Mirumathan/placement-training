package methods;
class phone{
	private String brand;
	private String model;
	private double price;
	public void setbrand(String b) {
		this.brand=b;
	}
	public void setmodel(String m) {
		this.model=m;
	}
	public void setprice(double p) {
		this.price=p;
	}
	public String getbrand() {
		return brand;
	}
	public String getmodel() {
		return model;
	}
	public double getprice() {
		return price;
	}
	
	
}

public class mobile {

	public static void main(String[] args) {
		phone m=new phone();
		m.setbrand("REALME");
		m.setmodel("GT 6T");
		m.setprice(30000);
		System.out.println("Brand : "+m.getbrand());
		System.out.println("Model: "+m.getmodel());
		System.out.println("Price : "+m.getprice());

	}

}
