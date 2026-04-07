public class CustomerAccount{ 
 
	private int cId ;
	private String cName ;
	private String emailId ;
	private String address ;
	private long phone ;
	private boolean primeMember ;
	private int cartItems ;
	
	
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
	
	public void setPrimeMember(boolean primeMember){
		this.primeMember = primeMember;
	}
	public boolean getPrimeMember(){
		return this.primeMember;
	}
	
	public void setCartItems(int cartItems){
		this.cartItems = cartItems;
	}
	public int getCartItems(){
		return this.cartItems;
	}
		
}