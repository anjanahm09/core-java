class Nykaa{
   NykaaAccount nykaaAccount ;
   
   public boolean createNykaaAccount(NykaaAccount nykaaAccount){
   boolean isAccountCreated = false;
		
		boolean isCustomerIdValid = false;
		boolean isCustomerNameValid = false;
		boolean isEmailValid = false;
		boolean isCityValid = false;
		boolean isProductValid = false;
		boolean isBrandValid = false;
		boolean isPriceValid = false;
		
		int cId = nykaaAccount.getCustomerId();
		if(cId > 0){
		    isCustomerIdValid = true ;
		}else{
			System.out.println("Customer Id not valid");
		}
		
		String cName = nykaaAccount.getCustomerName();
		if(cName != null && !cName.isEmpty()){
			isCustomerNameValid = true;
		}else{
			System.out.println("Customer Name not valid");
		}
		
		String emailId = nykaaAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String city = nykaaAccount.getCity();
		if(city != null && !city.isEmpty()){
			isCityValid = true;
		}else{
			System.out.println("City not valid");
		}
		
		String product = nykaaAccount.getProduct();
		if(product != null && !product.isEmpty()){
			isProductValid = true;
		}else{
			System.out.println("Product not valid");
		}
		
		String brand = nykaaAccount.getBrand();
		if(brand != null && !brand.isEmpty()){
			isBrandValid = true;
		}else{
			System.out.println("Brand not valid");
		}
		
		double price = nykaaAccount.getPrice();
		if(price > 0){
			isPriceValid = true;
		}else{
			System.out.println("Price not valid");
		}
		
		if(isCustomerIdValid == true && isCustomerNameValid == true && isEmailValid == true &&
		   isCityValid == true && isProductValid == true && isBrandValid == true &&
		   isPriceValid == true){
			this.nykaaAccount = nykaaAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getCustomerDetails(){
		System.out.println("Fetching Nykaa Customer Details...........");
		System.out.println("Customer Id is : "+nykaaAccount.getCustomerId());
		System.out.println("Customer Name is : "+nykaaAccount.getCustomerName());
		System.out.println("Email Id is : "+nykaaAccount.getEmail());
		System.out.println("City : "+nykaaAccount.getCity());
		System.out.println("Product : "+nykaaAccount.getProduct());
		System.out.println("Brand : "+nykaaAccount.getBrand());
		System.out.println("Price : "+nykaaAccount.getPrice());
	}
}