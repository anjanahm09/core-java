class Amazon{
   CustomerAccount customerAccount ;
   
   public boolean createCustomerAccount(CustomerAccount customerAccount){
   boolean isAccountCreated = false;
		
		boolean isCustomerIdValid = false;
		boolean isCustomerNameValid = false;
		boolean isEmailValid = false;
		boolean isAddressValid = false;
		boolean isPhoneValid = false;
		boolean isPrimeMemberValid = false;
		boolean isCartItemsValid = false;
		
		int cId = customerAccount.getCustomerId();
		if(cId > 0){
		    isCustomerIdValid = true ;
		}else{
			System.out.println("Customer Id not valid");
		}
		
		String cName = customerAccount.getCustomerName();
		if(cName != null && !cName.isEmpty()){
			isCustomerNameValid = true;
		}else{
			System.out.println("Customer Name not valid");
		}
		
		String emailId = customerAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String address = customerAccount.getAddress();
		if(address != null && !address.isEmpty()){
			isAddressValid = true;
		}else{
			System.out.println("Address not valid");
		}
		
		long phone = customerAccount.getPhone();
		if(phone > 0){
			isPhoneValid = true;
		}else{
			System.out.println("Phone not valid");
		}
		
		boolean prime = customerAccount.getPrimeMember();
		if(prime == true || prime == false){
			isPrimeMemberValid = true;
		}
		
		int cartItems = customerAccount.getCartItems();
		if(cartItems >= 0){
			isCartItemsValid = true;
		}else{
			System.out.println("Cart Items not valid");
		}
		
		if(isCustomerIdValid == true && isCustomerNameValid == true && isEmailValid == true &&
		   isAddressValid == true && isPhoneValid == true && isPrimeMemberValid == true &&
		   isCartItemsValid == true){
			this.customerAccount = customerAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getCustomerDetails(){
		System.out.println("Fetching Customer Details...........");
		System.out.println("Customer Id is : "+customerAccount.getCustomerId());
		System.out.println("Customer Name is : "+customerAccount.getCustomerName());
		System.out.println("Email Id is  : "+customerAccount.getEmail());
		System.out.println("Address is : "+customerAccount.getAddress());
		System.out.println("Phone is : "+customerAccount.getPhone());
		System.out.println("Prime Member : "+customerAccount.getPrimeMember());
		System.out.println("Cart Items : "+customerAccount.getCartItems());
	}
}