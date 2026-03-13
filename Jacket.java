class Jacket {

	String brand;
	String color;
	String size;
	double price;
	boolean isWinter;

	Jacket(){
		System.out.println("Jacket created using default constructor");
	}

	Jacket(String brand,String color,String size,double price,boolean isWinter){
		this.brand=brand;
		this.color=color;
		this.size=size;
		this.price=price;
		this.isWinter=isWinter;
	}
}
