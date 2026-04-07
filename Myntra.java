class Myntra{
   MyntraAccount myntraAccount ;
   
   public boolean createMyntraAccount(MyntraAccount myntraAccount){
   boolean isAccountCreated = false;
		
		boolean isCustomerIdValid = false;
		boolean isCustomerNameValid = false;
		boolean isEmailValid = false;
		boolean isAddressValid = false;
		boolean isPhoneValid = false;
		boolean isMembershipValid = false;
		boolean isOrdersValid = false;
		
		int cId = myntraAccount.getCustomerId();
		if(cId > 0){
		    isCustomerIdValid = true ;
		}else{
			System.out.println("Customer Id not valid");
		}
		
		String cName = myntraAccount.getCustomerName();
		if(cName != null && !cName.isEmpty()){
			isCustomerNameValid = true;
		}else{
			System.out.println("Customer Name not valid");
		}
		
		String emailId = myntraAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String address = myntraAccount.getAddress();
		if(address != null && !address.isEmpty()){
			isAddressValid = true;
		}else{
			System.out.println("Address not valid");
		}
		
		long phone = myntraAccount.getPhone();
		if(phone > 0){
			isPhoneValid = true;
		}else{
			System.out.println("Phone not valid");
		}
		
		String membership = myntraAccount.getMembership();
		if(membership != null && !membership.isEmpty()){
			isMembershipValid = true;
		}else{
			System.out.println("Membership not valid");
		}
		
		int orders = myntraAccount.getOrders();
		if(orders >= 0){
			isOrdersValid = true;
		}else{
			System.out.println("Orders not valid");
		}
		
		if(isCustomerIdValid == true && isCustomerNameValid == true && isEmailValid == true &&
		   isAddressValid == true && isPhoneValid == true && isMembershipValid == true &&
		   isOrdersValid == true){
			this.myntraAccount = myntraAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getCustomerDetails(){
		System.out.println("Fetching Myntra Customer Details...........");
		System.out.println("Customer Id is : "+myntraAccount.getCustomerId());
		System.out.println("Customer Name is : "+myntraAccount.getCustomerName());
		System.out.println("Email Id is  : "+myntraAccount.getEmail());
		System.out.println("Address is : "+myntraAccount.getAddress());
		System.out.println("Phone is : "+myntraAccount.getPhone());
		System.out.println("Membership : "+myntraAccount.getMembership());
		System.out.println("Orders : "+myntraAccount.getOrders());
	}
}