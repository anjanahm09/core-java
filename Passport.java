class Passport{
   PassportAccount passportAccount ;
   
   public boolean createPassportAccount(PassportAccount passportAccount){
   boolean isAccountCreated = false;
		
		boolean isApplicantIdValid = false;
		boolean isApplicantNameValid = false;
		boolean isEmailValid = false;
		boolean isAddressValid = false;
		boolean isPhoneValid = false;
		boolean isCountryValid = false;
		boolean isPassportTypeValid = false;
		
		int aId = passportAccount.getApplicantId();
		if(aId > 0){
		    isApplicantIdValid = true ;
		}else{
			System.out.println("Applicant Id not valid");
		}
		
		String aName = passportAccount.getApplicantName();
		if(aName != null && !aName.isEmpty()){
			isApplicantNameValid = true;
		}else{
			System.out.println("Applicant Name not valid");
		}
		
		String emailId = passportAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String address = passportAccount.getAddress();
		if(address != null && !address.isEmpty()){
			isAddressValid = true;
		}else{
			System.out.println("Address not valid");
		}
		
		long phone = passportAccount.getPhone();
		if(phone > 0){
			isPhoneValid = true;
		}else{
			System.out.println("Phone not valid");
		}
		
		String country = passportAccount.getCountry();
		if(country != null && !country.isEmpty()){
			isCountryValid = true;
		}else{
			System.out.println("Country not valid");
		}
		
		String passportType = passportAccount.getPassportType();
		if(passportType != null && !passportType.isEmpty()){
			isPassportTypeValid = true;
		}else{
			System.out.println("Passport Type not valid");
		}
		
		if(isApplicantIdValid == true && isApplicantNameValid == true && isEmailValid == true &&
		   isAddressValid == true && isPhoneValid == true && isCountryValid == true &&
		   isPassportTypeValid == true){
			this.passportAccount = passportAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getApplicantDetails(){
		System.out.println("Fetching Passport Details...........");
		System.out.println("Applicant Id is : "+passportAccount.getApplicantId());
		System.out.println("Applicant Name is : "+passportAccount.getApplicantName());
		System.out.println("Email Id is  : "+passportAccount.getEmail());
		System.out.println("Address is : "+passportAccount.getAddress());
		System.out.println("Phone is : "+passportAccount.getPhone());
		System.out.println("Country is : "+passportAccount.getCountry());
		System.out.println("Passport Type : "+passportAccount.getPassportType());
	}
}