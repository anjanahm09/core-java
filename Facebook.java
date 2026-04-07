class Facebook{
   UserAccount userAccount ;
   
   public boolean createUserAccount(UserAccount userAccount){
   boolean isAccountCreated = false;
		
		boolean isUserIdValid = false;
		boolean isUserNameValid = false;
		boolean isEmailValid = false;
		
		int uId = userAccount.getUserId();
		if(uId > 0){
		    isUserIdValid = true ;
		}else{
			System.out.println("User Id not valid");
		}
		
		String uName = userAccount.getUserName();
		if(uName != null && !uName.isEmpty()){
			isUserNameValid = true;
		}else{
			System.out.println("User Name not valid");
		}
		
		String emailId = userAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		if(isUserIdValid == true && isUserNameValid == true && isEmailValid == true){
			this.userAccount = userAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getUserDetails(){
		System.out.println("Fetching Account Details...........");
		System.out.println("User Id is : "+userAccount.getUserId());
		System.out.println("User Name is : "+userAccount.getUserName());
		System.out.println("Email Id is  : "+userAccount.getEmail());
	}
}