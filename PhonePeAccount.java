public class PhonePeAccount{ 
 
	private int uId ;
	private String uName ;
	private String emailId ;
	private String bankName ;
	private long mobileNumber ;
	private String upiId ;
	private double balance ;
	
	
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
	
	public void setBankName(String bankName){
		this.bankName = bankName;
	}
	public String getBankName(){
		return this.bankName;
	}
	
	public void setMobileNumber(long mobileNumber){
		this.mobileNumber = mobileNumber;
	}
	public long getMobileNumber(){
		return this.mobileNumber;
	}
	
	public void setUpiId(String upiId){
		this.upiId = upiId;
	}
	public String getUpiId(){
		return this.upiId;
	}
	
	public void setBalance(double balance){
		this.balance = balance;
	}
	public double getBalance(){
		return this.balance;
	}
}