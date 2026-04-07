class Flipkart{
   FlipkartAccount flipkartAccount ;
   
   public boolean createFlipkartAccount(FlipkartAccount flipkartAccount){
   boolean isAccountCreated = false;
		
		boolean isCustomerIdValid = false;
		boolean isCustomerNameValid = false;
		boolean isEmailValid = false;
		boolean isAddressValid = false;
		boolean isPhoneValid = false;
		boolean isMembershipValid = false;
		boolean isOrdersValid = false;
		
		int cId = flipkartAccount.getCustomerId();
		if(cId > 0){
		    isCustomerIdValid = true ;
		}else{
			System.out.println("Customer Id not valid");
		}
		
		String cName = flipkartAccount.getCustomerName();
		if(cName != null && !cName.isEmpty()){
			isCustomerNameValid = true;
		}else{
			System.out.println("Customer Name not valid");
		}
		
		String emailId = flipkartAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String address = flipkartAccount.getAddress();
		if(address != null && !address.isEmpty()){
			isAddressValid = true;
		}else{
			System.out.println("Address not valid");
		}
		
		long phone = flipkartAccount.getPhone();
		if(phone > 0){
			isPhoneValid = true;
		}else{
			System.out.println("Phone not valid");
		}
		
		String membership = flipkartAccount.getMembership();
		if(membership != null && !membership.isEmpty()){
			isMembershipValid = true;
		}else{
			System.out.println("Membership not valid");
		}
		
		int orders = flipkartAccount.getOrders();
		if(orders >= 0){
			isOrdersValid = true;
		}else{
			System.out.println("Orders not valid");
		}
		
		if(isCustomerIdValid == true && isCustomerNameValid == true && isEmailValid == true &&
		   isAddressValid == true && isPhoneValid == true && isMembershipValid == true &&
		   isOrdersValid == true){
			this.flipkartAccount = flipkartAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getCustomerDetails(){
		System.out.println("Fetching Customer Details...........");
		System.out.println("Customer Id is : "+flipkartAccount.getCustomerId());
		System.out.println("Customer Name is : "+flipkartAccount.getCustomerName());
		System.out.println("Email Id is  : "+flipkartAccount.getEmail());
		System.out.println("Address is : "+flipkartAccount.getAddress());
		System.out.println("Phone is : "+flipkartAccount.getPhone());
		System.out.println("Membership : "+flipkartAccount.getMembership());
		System.out.println("Orders : "+flipkartAccount.getOrders());
	}
}