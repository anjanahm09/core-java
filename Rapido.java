class Rapido{
   RapidoAccount rapidoAccount ;
   
   public boolean createRapidoAccount(RapidoAccount rapidoAccount){
   boolean isAccountCreated = false;
		
		boolean isRiderIdValid = false;
		boolean isRiderNameValid = false;
		boolean isEmailValid = false;
		boolean isPickupValid = false;
		boolean isDropValid = false;
		boolean isBikeTypeValid = false;
		boolean isFareValid = false;
		
		int rId = rapidoAccount.getRiderId();
		if(rId > 0){
		    isRiderIdValid = true ;
		}else{
			System.out.println("Rider Id not valid");
		}
		
		String rName = rapidoAccount.getRiderName();
		if(rName != null && !rName.isEmpty()){
			isRiderNameValid = true;
		}else{
			System.out.println("Rider Name not valid");
		}
		
		String emailId = rapidoAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String pickup = rapidoAccount.getPickupLocation();
		if(pickup != null && !pickup.isEmpty()){
			isPickupValid = true;
		}else{
			System.out.println("Pickup Location not valid");
		}
		
		String drop = rapidoAccount.getDropLocation();
		if(drop != null && !drop.isEmpty()){
			isDropValid = true;
		}else{
			System.out.println("Drop Location not valid");
		}
		
		String bike = rapidoAccount.getBikeType();
		if(bike != null && !bike.isEmpty()){
			isBikeTypeValid = true;
		}else{
			System.out.println("Bike Type not valid");
		}
		
		double fare = rapidoAccount.getFare();
		if(fare > 0){
			isFareValid = true;
		}else{
			System.out.println("Fare not valid");
		}
		
		if(isRiderIdValid == true && isRiderNameValid == true && isEmailValid == true &&
		   isPickupValid == true && isDropValid == true &&
		   isBikeTypeValid == true && isFareValid == true){
			this.rapidoAccount = rapidoAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getRideDetails(){
		System.out.println("Fetching Rapido Ride Details...........");
		System.out.println("Rider Id is : "+rapidoAccount.getRiderId());
		System.out.println("Rider Name is : "+rapidoAccount.getRiderName());
		System.out.println("Email Id is : "+rapidoAccount.getEmail());
		System.out.println("Pickup Location : "+rapidoAccount.getPickupLocation());
		System.out.println("Drop Location : "+rapidoAccount.getDropLocation());
		System.out.println("Bike Type : "+rapidoAccount.getBikeType());
		System.out.println("Fare : "+rapidoAccount.getFare());
	}
}