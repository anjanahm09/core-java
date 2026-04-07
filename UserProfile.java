public class UserProfile{ 
 
	private int uId ;
	private String uName ;
	private String emailId ;
	private int age ;
	private long phone ;
	private String country ;
	private int followers ;
	
	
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
	
	public void setAge(int age){
		this.age = age;
	}
	public int getAge(){
		return this.age;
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
	
	public void setFollowers(int followers){
		this.followers = followers;
	}
	public int getFollowers(){
		return this.followers;
	}
		
}