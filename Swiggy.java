class Swiggy{
   SwiggyAccount swiggyAccount ;
   
   public boolean createSwiggyAccount(SwiggyAccount swiggyAccount){
   boolean isAccountCreated = false;
		
		boolean isCustomerIdValid = false;
		boolean isCustomerNameValid = false;
		boolean isEmailValid = false;
		boolean isCityValid = false;
		boolean isRestaurantValid = false;
		boolean isFoodItemValid = false;
		boolean isBillAmountValid = false;
		
		int cId = swiggyAccount.getCustomerId();
		if(cId > 0){
		    isCustomerIdValid = true ;
		}else{
			System.out.println("Customer Id not valid");
		}
		
		String cName = swiggyAccount.getCustomerName();
		if(cName != null && !cName.isEmpty()){
			isCustomerNameValid = true;
		}else{
			System.out.println("Customer Name not valid");
		}
		
		String emailId = swiggyAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String city = swiggyAccount.getCity();
		if(city != null && !city.isEmpty()){
			isCityValid = true;
		}else{
			System.out.println("City not valid");
		}
		
		String restaurant = swiggyAccount.getRestaurant();
		if(restaurant != null && !restaurant.isEmpty()){
			isRestaurantValid = true;
		}else{
			System.out.println("Restaurant not valid");
		}
		
		String foodItem = swiggyAccount.getFoodItem();
		if(foodItem != null && !foodItem.isEmpty()){
			isFoodItemValid = true;
		}else{
			System.out.println("Food Item not valid");
		}
		
		double bill = swiggyAccount.getBillAmount();
		if(bill > 0){
			isBillAmountValid = true;
		}else{
			System.out.println("Bill Amount not valid");
		}
		
		if(isCustomerIdValid == true && isCustomerNameValid == true && isEmailValid == true &&
		   isCityValid == true && isRestaurantValid == true &&
		   isFoodItemValid == true && isBillAmountValid == true){
			this.swiggyAccount = swiggyAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getOrderDetails(){
		System.out.println("Fetching Swiggy Order Details...........");
		System.out.println("Customer Id is : "+swiggyAccount.getCustomerId());
		System.out.println("Customer Name is : "+swiggyAccount.getCustomerName());
		System.out.println("Email Id is : "+swiggyAccount.getEmail());
		System.out.println("City : "+swiggyAccount.getCity());
		System.out.println("Restaurant : "+swiggyAccount.getRestaurant());
		System.out.println("Food Item : "+swiggyAccount.getFoodItem());
		System.out.println("Bill Amount : "+swiggyAccount.getBillAmount());
	}
}