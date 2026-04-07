class Instagram{
   UserProfile userProfile ;
   
   public boolean createUserProfile(UserProfile userProfile){
   boolean isProfileCreated = false;
		
		boolean isUserIdValid = false;
		boolean isUserNameValid = false;
		boolean isEmailValid = false;
		boolean isAgeValid = false;
		boolean isPhoneValid = false;
		boolean isCountryValid = false;
		boolean isFollowersValid = false;
		
		int uId = userProfile.getUserId();
		if(uId > 0){
		    isUserIdValid = true ;
		}else{
			System.out.println("User Id not valid");
		}
		
		String uName = userProfile.getUserName();
		if(uName != null && !uName.isEmpty()){
			isUserNameValid = true;
		}else{
			System.out.println("User Name not valid");
		}
		
		String emailId = userProfile.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		int age = userProfile.getAge();
		if(age > 0){
			isAgeValid = true;
		}else{
			System.out.println("Age not valid");
		}
		
		long phone = userProfile.getPhone();
		if(phone > 0){
			isPhoneValid = true;
		}else{
			System.out.println("Phone not valid");
		}
		
		String country = userProfile.getCountry();
		if(country != null && !country.isEmpty()){
			isCountryValid = true;
		}else{
			System.out.println("Country not valid");
		}
		
		int followers = userProfile.getFollowers();
		if(followers >= 0){
			isFollowersValid = true;
		}else{
			System.out.println("Followers not valid");
		}
		
		if(isUserIdValid == true && isUserNameValid == true && isEmailValid == true &&
		   isAgeValid == true && isPhoneValid == true && isCountryValid == true &&
		   isFollowersValid == true){
			this.userProfile = userProfile;
			isProfileCreated = true;
		}
		return isProfileCreated;
	
   }
	
	public  void getUserDetails(){
		System.out.println("Fetching Profile Details...........");
		System.out.println("User Id is : "+userProfile.getUserId());
		System.out.println("User Name is : "+userProfile.getUserName());
		System.out.println("Email Id is  : "+userProfile.getEmail());
		System.out.println("Age is : "+userProfile.getAge());
		System.out.println("Phone is : "+userProfile.getPhone());
		System.out.println("Country is : "+userProfile.getCountry());
		System.out.println("Followers : "+userProfile.getFollowers());
	}
}