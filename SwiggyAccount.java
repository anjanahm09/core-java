public class SwiggyAccount{ 
 
	private int cId ;
	private String cName ;
	private String emailId ;
	private String city ;
	private String restaurant ;
	private String foodItem ;
	private double billAmount ;
	
	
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
	
	public void setRestaurant(String restaurant){
		this.restaurant = restaurant;
	}
	public String getRestaurant(){
		return this.restaurant;
	}
	
	public void setFoodItem(String foodItem){
		this.foodItem = foodItem;
	}
	public String getFoodItem(){
		return this.foodItem;
	}
	
	public void setBillAmount(double billAmount){
		this.billAmount = billAmount;
	}
	public double getBillAmount(){
		return this.billAmount;
	}
}