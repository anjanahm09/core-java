public class MeeshoAccount{ 
 
	private int sId ;
	private String sName ;
	private String emailId ;
	private String city ;
	private String product ;
	private int quantity ;
	private double price ;
	
	
	public void setSellerId(int sId){
		this.sId = sId;
	}
	public int getSellerId(){
		return this.sId;
	}
	
	public void setSellerName(String sName){
		this.sName = sName;
	}
	public String getSellerName(){
		return this.sName;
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
	
	public void setQuantity(int quantity){
		this.quantity = quantity;
	}
	public int getQuantity(){
		return this.quantity;
	}
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
}