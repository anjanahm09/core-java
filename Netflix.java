class Netflix{
   UserSubscription userSubscription ;
   
   public boolean createUserSubscription(UserSubscription userSubscription){
   boolean isSubscriptionCreated = false;
		
		boolean isUserIdValid = false;
		boolean isUserNameValid = false;
		boolean isEmailValid = false;
		boolean isPlanValid = false;
		boolean isPhoneValid = false;
		boolean isCountryValid = false;
		boolean isScreensValid = false;
		
		int uId = userSubscription.getUserId();
		if(uId > 0){
		    isUserIdValid = true ;
		}else{
			System.out.println("User Id not valid");
		}
		
		String uName = userSubscription.getUserName();
		if(uName != null && !uName.isEmpty()){
			isUserNameValid = true;
		}else{
			System.out.println("User Name not valid");
		}
		
		String emailId = userSubscription.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String plan = userSubscription.getPlan();
		if(plan != null && !plan.isEmpty()){
			isPlanValid = true;
		}else{
			System.out.println("Plan not valid");
		}
		
		long phone = userSubscription.getPhone();
		if(phone > 0){
			isPhoneValid = true;
		}else{
			System.out.println("Phone not valid");
		}
		
		String country = userSubscription.getCountry();
		if(country != null && !country.isEmpty()){
			isCountryValid = true;
		}else{
			System.out.println("Country not valid");
		}
		
		int screens = userSubscription.getScreens();
		if(screens > 0){
			isScreensValid = true;
		}else{
			System.out.println("Screens not valid");
		}
		
		if(isUserIdValid == true && isUserNameValid == true && isEmailValid == true &&
		   isPlanValid == true && isPhoneValid == true && isCountryValid == true &&
		   isScreensValid == true){
			this.userSubscription = userSubscription;
			isSubscriptionCreated = true;
		}
		return isSubscriptionCreated;
	
   }
	
	public  void getUserDetails(){
		System.out.println("Fetching Subscription Details...........");
		System.out.println("User Id is : "+userSubscription.getUserId());
		System.out.println("User Name is : "+userSubscription.getUserName());
		System.out.println("Email Id is  : "+userSubscription.getEmail());
		System.out.println("Plan is : "+userSubscription.getPlan());
		System.out.println("Phone is : "+userSubscription.getPhone());
		System.out.println("Country is : "+userSubscription.getCountry());
		System.out.println("Screens : "+userSubscription.getScreens());
	}
}