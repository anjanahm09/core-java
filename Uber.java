class Uber{
   UberAccount uberAccount ;
   
   public boolean createUberAccount(UberAccount uberAccount){
   boolean isAccountCreated = false;
		
		boolean isRiderIdValid = false;
		boolean isRiderNameValid = false;
		boolean isEmailValid = false;
		boolean isPickupLocationValid = false;
		boolean isDropLocationValid = false;
		boolean isRideTypeValid = false;
		boolean isFareValid = false;
		
		int rId = uberAccount.getRiderId();
		if(rId > 0){
		    isRiderIdValid = true ;
		}else{
			System.out.println("Rider Id not valid");
		}
		
		String rName = uberAccount.getRiderName();
		if(rName != null && !rName.isEmpty()){
			isRiderNameValid = true;
		}else{
			System.out.println("Rider Name not valid");
		}
		
		String emailId = uberAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String pickup = uberAccount.getPickupLocation();
		if(pickup != null && !pickup.isEmpty()){
			isPickupLocationValid = true;
		}else{
			System.out.println("Pickup Location not valid");
		}
		
		String drop = uberAccount.getDropLocation();
		if(drop != null && !drop.isEmpty()){
			isDropLocationValid = true;
		}else{
			System.out.println("Drop Location not valid");
		}
		
		String rideType = uberAccount.getRideType();
		if(rideType != null && !rideType.isEmpty()){
			isRideTypeValid = true;
		}else{
			System.out.println("Ride Type not valid");
		}
		
		double fare = uberAccount.getFare();
		if(fare > 0){
			isFareValid = true;
		}else{
			System.out.println("Fare not valid");
		}
		
		if(isRiderIdValid == true && isRiderNameValid == true && isEmailValid == true &&
		   isPickupLocationValid == true && isDropLocationValid == true &&
		   isRideTypeValid == true && isFareValid == true){
			this.uberAccount = uberAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getRideDetails(){
		System.out.println("Fetching Ride Details...........");
		System.out.println("Rider Id is : "+uberAccount.getRiderId());
		System.out.println("Rider Name is : "+uberAccount.getRiderName());
		System.out.println("Email Id is : "+uberAccount.getEmail());
		System.out.println("Pickup Location : "+uberAccount.getPickupLocation());
		System.out.println("Drop Location : "+uberAccount.getDropLocation());
		System.out.println("Ride Type : "+uberAccount.getRideType());
		System.out.println("Fare : "+uberAccount.getFare());
	}
}