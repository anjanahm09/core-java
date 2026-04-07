class FlipkartRunner{
     
	 public static void main(String[] account){
		 
		 Flipkart flipkart = new Flipkart();
		 
		 FlipkartAccount customerOne = new FlipkartAccount();
		     customerOne.setCustomerId(1);
			 customerOne.setCustomerName("Anjana");
			 customerOne.setEmail("anjana@gmail.com");
			 customerOne.setAddress("Bangalore");
			 customerOne.setPhone(6366630421L);
			 customerOne.setMembership("Plus");
			 customerOne.setOrders(5);
			 
			 boolean ref = flipkart.createFlipkartAccount(customerOne);
			 System.out.println(ref);
			 flipkart.getCustomerDetails();
			 
			 
		 FlipkartAccount customerTwo = new FlipkartAccount();
		     customerTwo.setCustomerId(2);
			 customerTwo.setCustomerName("Mithun");
			 customerTwo.setEmail("mithun@gmail.com");
			 customerTwo.setAddress("Mysore");
			 customerTwo.setPhone(9876543211L);
			 customerTwo.setMembership("Normal");
			 customerTwo.setOrders(2);
			 
			 ref = flipkart.createFlipkartAccount(customerTwo);
			 System.out.println(ref);
			 flipkart.getCustomerDetails();
			 
			 
		 FlipkartAccount customerThree = new FlipkartAccount();
		     customerThree.setCustomerId(3);
			 customerThree.setCustomerName("Paddu");
			 customerThree.setEmail("paddu@gmail.com");
			 customerThree.setAddress("Udupi");
			 customerThree.setPhone(7354629872L);
			 customerThree.setMembership("Plus");
			 customerThree.setOrders(7);
			 
			 ref = flipkart.createFlipkartAccount(customerThree);
			 System.out.println(ref);
			 flipkart.getCustomerDetails();
			 
			 
		 FlipkartAccount customerFour = new FlipkartAccount();
		     customerFour.setCustomerId(4);
			 customerFour.setCustomerName("Priya");
			 customerFour.setEmail("priya@gmail.com");
			 customerFour.setAddress("Mangalore");
			 customerFour.setPhone(8745362345L);
			 customerFour.setMembership("Normal");
			 customerFour.setOrders(3);
			 
			 ref = flipkart.createFlipkartAccount(customerFour);
			 System.out.println(ref);
			 flipkart.getCustomerDetails();
			 
			 
		 FlipkartAccount customerFive = new FlipkartAccount();
		     customerFive.setCustomerId(5);
			 customerFive.setCustomerName("Arjun");
			 customerFive.setEmail("arjun@gmail.com");
			 customerFive.setAddress("Hubli");
			 customerFive.setPhone(75435679543L);
			 customerFive.setMembership("Plus");
			 customerFive.setOrders(10);
			 
			 ref = flipkart.createFlipkartAccount(customerFive);
			 System.out.println(ref);
			 flipkart.getCustomerDetails();
	 
	 }
}