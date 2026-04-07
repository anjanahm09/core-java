public class NykaaAccount{ 
 
	private int cId ;
	private String cName ;
	private String emailId ;
	private String city ;
	private String product ;
	private String brand ;
	private double price ;
	
	
	public void setCustomerId(int cId){
		this.cId = cId;
	}
	public int getCustomerId(){
		return this.cId;
	}
	
	public void setCustomerName(String cName){
		this.cName = cName;
	}
	public String getCustomerName(){
		return this.cName;
	}
	
	public void setEmail(String emailId){
		this.emailId = emailId;
	}
	public String getEmail(){
		return this.emailId;
	}
	
	public void setCity(String city){
		this.city = city;
	}
	public String getCity(){
		return this.city;
	}
	
	public void setProduct(String product){
		this.product = product;
	}
	public String getProduct(){
		return this.product;
	}
	
	public void setBrand(String brand){
		this.brand = brand;
	}
	public String getBrand(){
		return this.brand;
	}
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
}