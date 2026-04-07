public class RapidoAccount{ 
 
	private int rId ;
	private String rName ;
	private String emailId ;
	private String pickupLocation ;
	private String dropLocation ;
	private String bikeType ;
	private double fare ;
	
	
	public void setRiderId(int rId){
		this.rId = rId;
	}
	public int getRiderId(){
		return this.rId;
	}
	
	public void setRiderName(String rName){
		this.rName = rName;
	}
	public String getRiderName(){
		return this.rName;
	}
	
	public void setEmail(String emailId){
		this.emailId = emailId;
	}
	public String getEmail(){
		return this.emailId;
	}
	
	public void setPickupLocation(String pickupLocation){
		this.pickupLocation = pickupLocation;
	}
	public String getPickupLocation(){
		return this.pickupLocation;
	}
	
	public void setDropLocation(String dropLocation){
		this.dropLocation = dropLocation;
	}
	public String getDropLocation(){
		return this.dropLocation;
	}
	
	public void setBikeType(String bikeType){
		this.bikeType = bikeType;
	}
	public String getBikeType(){
		return this.bikeType;
	}
	
	public void setFare(double fare){
		this.fare = fare;
	}
	public double getFare(){
		return this.fare;
	}
}