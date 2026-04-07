public class FlipkartAccount{ 
 
	private int cId ;
	private String cName ;
	private String emailId ;
	private String address ;
	private long phone ;
	private String membership ;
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
	
	public void setMembership(String membership){
		this.membership = membership;
	}
	public String getMembership(){
		return this.membership;
	}
	
	public void setOrders(int orders){
		this.orders = orders;
	}
	public int getOrders(){
		return this.orders;
	}
		
}