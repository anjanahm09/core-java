public class ZomatoAccount{ 
 
	private int cId ;
	private String cName ;
	private String emailId ;
	private String address ;
	private long phone ;
	private String restaurant ;
	private int orders ;
	
	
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
	
	public void setAddress(String address){
		this.address = address;
	}
	public String getAddress(){
		return this.address;
	}
	
	public void setPhone(long phone){
		this.phone = phone;
	}
	public long getPhone(){
		return this.phone;
	}
	
	public void setRestaurant(String restaurant){
		this.restaurant = restaurant;
	}
	public String getRestaurant(){
		return this.restaurant;
	}
	
	public void setOrders(int orders){
		this.orders = orders;
	}
	public int getOrders(){
		return this.orders;
	}
		
}