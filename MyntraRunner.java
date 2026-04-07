class MyntraRunner{
     
	 public static void main(String[] account){
		 
		 Myntra myntra = new Myntra();
		 
		 MyntraAccount customerOne = new MyntraAccount();
		     customerOne.setCustomerId(1);
			 customerOne.setCustomerName("Anjana");
			 customerOne.setEmail("anjana@gmail.com");
			 customerOne.setAddress("Bangalore");
			 customerOne.setPhone(6366630421L);
			 customerOne.setMembership("Insider");
			 customerOne.setOrders(4);
			 
			 boolean ref = myntra.createMyntraAccount(customerOne);
			 System.out.println(ref);
			 myntra.getCustomerDetails();
			 
			 
		 MyntraAccount customerTwo = new MyntraAccount();
		     customerTwo.setCustomerId(2);
			 customerTwo.setCustomerName("Mithun");
			 customerTwo.setEmail("mithun@gmail.com");
			 customerTwo.setAddress("Mysore");
			 customerTwo.setPhone(9876543211L);
			 customerTwo.setMembership("Normal");
			 customerTwo.setOrders(2);
			 
			 ref = myntra.createMyntraAccount(customerTwo);
			 System.out.println(ref);
			 myntra.getCustomerDetails();
			 
			 
		 MyntraAccount customerThree = new MyntraAccount();
		     customerThree.setCustomerId(3);
			 customerThree.setCustomerName("Manju");
			 customerThree.setEmail("manju@gmail.com");
			 customerThree.setAddress("Hassan");
			 customerThree.setPhone(9481241247L);
			 customerThree.setMembership("Insider");
			 customerThree.setOrders(6);
			 
			 ref = myntra.createMyntraAccount(customerThree);
			 System.out.println(ref);
			 myntra.getCustomerDetails();
			 
			 
		 MyntraAccount customerFour = new MyntraAccount();
		     customerFour.setCustomerId(4);
			 customerFour.setCustomerName("Kavitha");
			 customerFour.setEmail("kavitha@gmail.com");
			 customerFour.setAddress("Chikkamagaluru");
			 customerFour.setPhone(6479864325L);
			 customerFour.setMembership("Normal");
			 customerFour.setOrders(3);
			 
			 ref = myntra.createMyntraAccount(customerFour);
			 System.out.println(ref);
			 myntra.getCustomerDetails();
			 
			 
		 MyntraAccount customerFive = new MyntraAccount();
		     customerFive.setCustomerId(5);
			 customerFive.setCustomerName("Videep");
			 customerFive.setEmail("videep@gmail.com");
			 customerFive.setAddress("Hubli");
			 customerFive.setPhone(8365478934L);
			 customerFive.setMembership("Insider");
			 customerFive.setOrders(8);
			 
			 ref = myntra.createMyntraAccount(customerFive);
			 System.out.println(ref);
			 myntra.getCustomerDetails();
	 
	 }
}