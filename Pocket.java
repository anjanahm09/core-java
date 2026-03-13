class Pocket{

	String type;
	String color;
	int capacity;

	Pocket(){
		System.out.println("Pocket created using default constructor");
	}

	Pocket(String type,String color,int capacity){
		this.type=type;
		this.color=color;
		this.capacity=capacity;
	}
}
