public class UserAccount{ 
 
	private int uId ;
	private String uName ;
	private String emailId ;
	
	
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
		
}