public class UserSubscription{ 
 
	private int uId ;
	private String uName ;
	private String emailId ;
	private String plan ;
	private long phone ;
	private String country ;
	private int screens ;
	
	
	public void setUserId(int uId){
		this.uId = uId;
	}
	public int getUserId(){
		return this.uId;
	}
	
	public void setUserName(String uName){
		this.uName = uName;
	}
	public String getUserName(){
		return this.uName;
	}
	
	public void setEmail(String emailId){
		this.emailId = emailId;
	}
	public String getEmail(){
		return this.emailId;
	}
	
	public void setPlan(String plan){
		this.plan = plan;
	}
	public String getPlan(){
		return this.plan;
	}
	
	public void setPhone(long phone){
		this.phone = phone;
	}
	public long getPhone(){
		return this.phone;
	}
	
	public void setCountry(String country){
		this.country = country;
	}
	public String getCountry(){
		return this.country;
	}
	
	public void setScreens(int screens){
		this.screens = screens;
	}
	public int getScreens(){
		return this.screens;
	}
		
}