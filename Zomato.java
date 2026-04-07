class Zomato{
   ZomatoAccount zomatoAccount ;
   
   public boolean createZomatoAccount(ZomatoAccount zomatoAccount){
   boolean isAccountCreated = false;
		
		boolean isCustomerIdValid = false;
		boolean isCustomerNameValid = false;
		boolean isEmailValid = false;
		boolean isAddressValid = false;
		boolean isPhoneValid = false;
		boolean isRestaurantValid = false;
		boolean isOrdersValid = false;
		
		int cId = zomatoAccount.getCustomerId();
		if(cId > 0){
		    isCustomerIdValid = true ;
		}else{
			System.out.println("Customer Id not valid");
		}
		
		String cName = zomatoAccount.getCustomerName();
		if(cName != null && !cName.isEmpty()){
			isCustomerNameValid = true;
		}else{
			System.out.println("Customer Name not valid");
		}
		
		String emailId = zomatoAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String address = zomatoAccount.getAddress();
		if(address != null && !address.isEmpty()){
			isAddressValid = true;
		}else{
			System.out.println("Address not valid");
		}
		
		long phone = zomatoAccount.getPhone();
		if(phone > 0){
			isPhoneValid = true;
		}else{
			System.out.println("Phone not valid");
		}
		
		String restaurant = zomatoAccount.getRestaurant();
		if(restaurant != null && !restaurant.isEmpty()){
			isRestaurantValid = true;
		}else{
			System.out.println("Restaurant not valid");
		}
		
		int orders = zomatoAccount.getOrders();
		if(orders >= 0){
			isOrdersValid = true;
		}else{
			System.out.println("Orders not valid");
		}
		
		if(isCustomerIdValid == true && isCustomerNameValid == true && isEmailValid == true &&
		   isAddressValid == true && isPhoneValid == true && isRestaurantValid == true &&
		   isOrdersValid == true){
			this.zomatoAccount = zomatoAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getCustomerDetails(){
		System.out.println("Fetching Zomato Customer Details...........");
		System.out.println("Customer Id is : "+zomatoAccount.getCustomerId());
		System.out.println("Customer Name is : "+zomatoAccount.getCustomerName());
		System.out.println("Email Id is  : "+zomatoAccount.getEmail());
		System.out.println("Address is : "+zomatoAccount.getAddress());
		System.out.println("Phone is : "+zomatoAccount.getPhone());
		System.out.println("Restaurant : "+zomatoAccount.getRestaurant());
		System.out.println("Orders : "+zomatoAccount.getOrders());
	}
}