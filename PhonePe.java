class PhonePe{
   PhonePeAccount phonePeAccount ;
   
   public boolean createPhonePeAccount(PhonePeAccount phonePeAccount){
   boolean isAccountCreated = false;
		
		boolean isUserIdValid = false;
		boolean isUserNameValid = false;
		boolean isEmailValid = false;
		boolean isBankNameValid = false;
		boolean isMobileNumberValid = false;
		boolean isUpiIdValid = false;
		boolean isBalanceValid = false;
		
		int uId = phonePeAccount.getUserId();
		if(uId > 0){
		    isUserIdValid = true ;
		}else{
			System.out.println("User Id not valid");
		}
		
		String uName = phonePeAccount.getUserName();
		if(uName != null && !uName.isEmpty()){
			isUserNameValid = true;
		}else{
			System.out.println("User Name not valid");
		}
		
		String emailId = phonePeAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String bank = phonePeAccount.getBankName();
		if(bank != null && !bank.isEmpty()){
			isBankNameValid = true;
		}else{
			System.out.println("Bank Name not valid");
		}
		
		long mobile = phonePeAccount.getMobileNumber();
		if(mobile > 0){
			isMobileNumberValid = true;
		}else{
			System.out.println("Mobile Number not valid");
		}
		
		String upi = phonePeAccount.getUpiId();
		if(upi != null && !upi.isEmpty()){
			isUpiIdValid = true;
		}else{
			System.out.println("UPI Id not valid");
		}
		
		double balance = phonePeAccount.getBalance();
		if(balance >= 0){
			isBalanceValid = true;
		}else{
			System.out.println("Balance not valid");
		}
		
		if(isUserIdValid == true && isUserNameValid == true && isEmailValid == true &&
		   isBankNameValid == true && isMobileNumberValid == true &&
		   isUpiIdValid == true && isBalanceValid == true){
			this.phonePeAccount = phonePeAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getUserDetails(){
		System.out.println("Fetching PhonePe User Details...........");
		System.out.println("User Id is : "+phonePeAccount.getUserId());
		System.out.println("User Name is : "+phonePeAccount.getUserName());
		System.out.println("Email Id is : "+phonePeAccount.getEmail());
		System.out.println("Bank Name : "+phonePeAccount.getBankName());
		System.out.println("Mobile Number : "+phonePeAccount.getMobileNumber());
		System.out.println("UPI Id : "+phonePeAccount.getUpiId());
		System.out.println("Balance : "+phonePeAccount.getBalance());
	}
}