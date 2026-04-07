public class AjioAccount{ 
 
	private int bId ;
	private String bName ;
	private String emailId ;
	private String city ;
	private String product ;
	private String size ;
	private double price ;
	
	
	public void setBuyerId(int bId){
		this.bId = bId;
	}
	public int getBuyerId(){
		return this.bId;
	}
	
	public void setBuyerName(String bName){
		this.bName = bName;
	}
	public String getBuyerName(){
		return this.bName;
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
	
	public void setSize(String size){
		this.size = size;
	}
	public String getSize(){
		return this.size;
	}
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
}