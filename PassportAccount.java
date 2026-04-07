public class PassportAccount{ 
 
	private int aId ;
	private String aName ;
	private String emailId ;
	private String address ;
	private long phone ;
	private String country ;
	private String passportType ;
	
	
	public void setApplicantId(int aId){
		this.aId = aId;
	}
	public int getApplicantId(){
		return this.aId;
	}
	
	public void setApplicantName(String aName){
		this.aName = aName;
	}
	public String getApplicantName(){
		return this.aName;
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
	
	public void setCountry(String country){
		this.country = country;
	}
	public String getCountry(){
		return this.country;
	}
	
	public void setPassportType(String passportType){
		this.passportType = passportType;
	}
	public String getPassportType(){
		return this.passportType;
	}
		
}