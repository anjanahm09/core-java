class AmazonRunner{
     
	 public static void main(String[] account){
	   
		 
		 Amazon amazon = new Amazon();
		 
		 CustomerAccount customerOne = new CustomerAccount();
		     customerOne.setCustomerId(1);
			 customerOne.setCustomerName("Anjana");
			 customerOne.setEmail("anjana@gmail.com");
			 customerOne.setAddress("Bangalore");
			 customerOne.setPhone(6366630421L);
			 customerOne.setPrimeMember(true);
			 customerOne.setCartItems(3);
			 
			 boolean ref = amazon.createCustomerAccount(customerOne);
			 System.out.println(ref);
			 amazon.getCustomerDetails();
			 
			 
		 CustomerAccount customerTwo = new CustomerAccount();
		     customerTwo.setCustomerId(2);
			 customerTwo.setCustomerName("Mithun");
			 customerTwo.setEmail("mithun@gmail.com");
			 customerTwo.setAddress("Belur");
			 customerTwo.setPhone(9876543211L);
			 customerTwo.setPrimeMember(false);
			 customerTwo.setCartItems(1);
			 
			 ref = amazon.createCustomerAccount(customerTwo);
			 System.out.println(ref);
			 amazon.getCustomerDetails();
			 
			 
		 CustomerAccount customerThree = new CustomerAccount();
		     customerThree.setCustomerId(3);
			 customerThree.setCustomerName("Megha");
			 customerThree.setEmail("megha@gmail.com");
			 customerThree.setAddress("Udupi");
			 customerThree.setPhone(7628542863L);
			 customerThree.setPrimeMember(true);
			 customerThree.setCartItems(5);
			 
			 ref = amazon.createCustomerAccount(customerThree);
			 System.out.println(ref);
			 amazon.getCustomerDetails();
			 
			 
		 CustomerAccount customerFour = new CustomerAccount();
		     customerFour.setCustomerId(4);
			 customerFour.setCustomerName("Manoj");
			 customerFour.setEmail("manoj@gmail.com");
			 customerFour.setAddress("Mysuru");
			 customerFour.setPhone(8725764972L);
			 customerFour.setPrimeMember(false);
			 customerFour.setCartItems(2);
			 
			 ref = amazon.createCustomerAccount(customerFour);
			 System.out.println(ref);
			 amazon.getCustomerDetails();
			 
			 
		 CustomerAccount customerFive = new CustomerAccount();
		     customerFive.setCustomerId(5);
			 customerFive.setCustomerName("Thanvi");
			 customerFive.setEmail("tanvi@gmail.com");
			 customerFive.setAddress("Hassan");
			 customerFive.setPhone(7829092823L);
			 customerFive.setPrimeMember(true);
			 customerFive.setCartItems(4);
			 
			 ref = amazon.createCustomerAccount(customerFive);
			 System.out.println(ref);
			 amazon.getCustomerDetails();
	 
	 }
}