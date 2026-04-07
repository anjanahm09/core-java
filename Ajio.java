class Ajio{
   AjioAccount ajioAccount ;
   
   public boolean createAjioAccount(AjioAccount ajioAccount){
   boolean isAccountCreated = false;
		
		boolean isBuyerIdValid = false;
		boolean isBuyerNameValid = false;
		boolean isEmailValid = false;
		boolean isCityValid = false;
		boolean isProductValid = false;
		boolean isSizeValid = false;
		boolean isPriceValid = false;
		
		int bId = ajioAccount.getBuyerId();
		if(bId > 0){
		    isBuyerIdValid = true ;
		}else{
			System.out.println("Buyer Id not valid");
		}
		
		String bName = ajioAccount.getBuyerName();
		if(bName != null && !bName.isEmpty()){
			isBuyerNameValid = true;
		}else{
			System.out.println("Buyer Name not valid");
		}
		
		String emailId = ajioAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String city = ajioAccount.getCity();
		if(city != null && !city.isEmpty()){
			isCityValid = true;
		}else{
			System.out.println("City not valid");
		}
		
		String product = ajioAccount.getProduct();
		if(product != null && !product.isEmpty()){
			isProductValid = true;
		}else{
			System.out.println("Product not valid");
		}
		
		String size = ajioAccount.getSize();
		if(size != null && !size.isEmpty()){
			isSizeValid = true;
		}else{
			System.out.println("Size not valid");
		}
		
		double price = ajioAccount.getPrice();
		if(price > 0){
			isPriceValid = true;
		}else{
			System.out.println("Price not valid");
		}
		
		if(isBuyerIdValid == true && isBuyerNameValid == true && isEmailValid == true &&
		   isCityValid == true && isProductValid == true && isSizeValid == true &&
		   isPriceValid == true){
			this.ajioAccount = ajioAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getOrderDetails(){
		System.out.println("Fetching Ajio Order Details...........");
		System.out.println("Buyer Id is : "+ajioAccount.getBuyerId());
		System.out.println("Buyer Name is : "+ajioAccount.getBuyerName());
		System.out.println("Email Id is : "+ajioAccount.getEmail());
		System.out.println("City : "+ajioAccount.getCity());
		System.out.println("Product : "+ajioAccount.getProduct());
		System.out.println("Size : "+ajioAccount.getSize());
		System.out.println("Price : "+ajioAccount.getPrice());
	}
}