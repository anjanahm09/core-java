class Meesho{
   MeeshoAccount meeshoAccount ;
   
   public boolean createMeeshoAccount(MeeshoAccount meeshoAccount){
   boolean isAccountCreated = false;
		
		boolean isSellerIdValid = false;
		boolean isSellerNameValid = false;
		boolean isEmailValid = false;
		boolean isCityValid = false;
		boolean isProductValid = false;
		boolean isQuantityValid = false;
		boolean isPriceValid = false;
		
		int sId = meeshoAccount.getSellerId();
		if(sId > 0){
		    isSellerIdValid = true ;
		}else{
			System.out.println("Seller Id not valid");
		}
		
		String sName = meeshoAccount.getSellerName();
		if(sName != null && !sName.isEmpty()){
			isSellerNameValid = true;
		}else{
			System.out.println("Seller Name not valid");
		}
		
		String emailId = meeshoAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String city = meeshoAccount.getCity();
		if(city != null && !city.isEmpty()){
			isCityValid = true;
		}else{
			System.out.println("City not valid");
		}
		
		String product = meeshoAccount.getProduct();
		if(product != null && !product.isEmpty()){
			isProductValid = true;
		}else{
			System.out.println("Product not valid");
		}
		
		int quantity = meeshoAccount.getQuantity();
		if(quantity > 0){
			isQuantityValid = true;
		}else{
			System.out.println("Quantity not valid");
		}
		
		double price = meeshoAccount.getPrice();
		if(price > 0){
			isPriceValid = true;
		}else{
			System.out.println("Price not valid");
		}
		
		if(isSellerIdValid == true && isSellerNameValid == true && isEmailValid == true &&
		   isCityValid == true && isProductValid == true &&
		   isQuantityValid == true && isPriceValid == true){
			this.meeshoAccount = meeshoAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getOrderDetails(){
		System.out.println("Fetching Meesho Seller Details...........");
		System.out.println("Seller Id is : "+meeshoAccount.getSellerId());
		System.out.println("Seller Name is : "+meeshoAccount.getSellerName());
		System.out.println("Email Id is : "+meeshoAccount.getEmail());
		System.out.println("City : "+meeshoAccount.getCity());
		System.out.println("Product : "+meeshoAccount.getProduct());
		System.out.println("Quantity : "+meeshoAccount.getQuantity());
		System.out.println("Price : "+meeshoAccount.getPrice());
	}
}