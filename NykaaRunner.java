class NykaaRunner{
     
	 public static void main(String[] account){
		 
		 Nykaa nykaa = new Nykaa();
		 
		 NykaaAccount customerOne = new NykaaAccount();
		     customerOne.setCustomerId(201);
			 customerOne.setCustomerName("Lavanya");
			 customerOne.setEmail("lavanya@gmail.com");
			 customerOne.setCity("Delhi");
			 customerOne.setProduct("Lipstick");
			 customerOne.setBrand("Lakme");
			 customerOne.setPrice(799);
			 
			 boolean ref = nykaa.createNykaaAccount(customerOne);
			 System.out.println(ref);
			 nykaa.getCustomerDetails();
			 
			 
		 NykaaAccount customerTwo = new NykaaAccount();
		     customerTwo.setCustomerId(202);
			 customerTwo.setCustomerName("Ishita");
			 customerTwo.setEmail("ishita@gmail.com");
			 customerTwo.setCity("Mumbai");
			 customerTwo.setProduct("Foundation");
			 customerTwo.setBrand("Maybelline");
			 customerTwo.setPrice(999);
			 
			 ref = nykaa.createNykaaAccount(customerTwo);
			 System.out.println(ref);
			 nykaa.getCustomerDetails();
			 
			 
		 NykaaAccount customerThree = new NykaaAccount();
		     customerThree.setCustomerId(203);
			 customerThree.setCustomerName("Ritu");
			 customerThree.setEmail("ritu@gmail.com");
			 customerThree.setCity("Jaipur");
			 customerThree.setProduct("Face Wash");
			 customerThree.setBrand("Himalaya");
			 customerThree.setPrice(299);
			 
			 ref = nykaa.createNykaaAccount(customerThree);
			 System.out.println(ref);
			 nykaa.getCustomerDetails();
			 
			 
		 NykaaAccount customerFour = new NykaaAccount();
		     customerFour.setCustomerId(204);
			 customerFour.setCustomerName("Tanvi");
			 customerFour.setEmail("tanvi@gmail.com");
			 customerFour.setCity("Lucknow");
			 customerFour.setProduct("Moisturizer");
			 customerFour.setBrand("Nivea");
			 customerFour.setPrice(450);
			 
			 ref = nykaa.createNykaaAccount(customerFour);
			 System.out.println(ref);
			 nykaa.getCustomerDetails();
			 
			 
		 NykaaAccount customerFive = new NykaaAccount();
		     customerFive.setCustomerId(205);
			 customerFive.setCustomerName("Kavita");
			 customerFive.setEmail("kavita@gmail.com");
			 customerFive.setCity("Banglore");
			 customerFive.setProduct("Perfume");
			 customerFive.setBrand("Bella Vita");
			 customerFive.setPrice(1599);
			 
			 ref = nykaa.createNykaaAccount(customerFive);
			 System.out.println(ref);
			 nykaa.getCustomerDetails();
	 }
}