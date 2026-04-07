class RapidoRunner{
     
	 public static void main(String[] account){
		 
		 Rapido rapido = new Rapido();
		 
		 RapidoAccount riderOne = new RapidoAccount();
		     riderOne.setRiderId(301);
			 riderOne.setRiderName("Harish");
			 riderOne.setEmail("harish@gmail.com");
			 riderOne.setPickupLocation("Rajajinagar");
			 riderOne.setDropLocation("Malleshwaram");
			 riderOne.setBikeType("Bike");
			 riderOne.setFare(90);
			 
			 boolean ref = rapido.createRapidoAccount(riderOne);
			 System.out.println(ref);
			 rapido.getRideDetails();
			 
			 
		 RapidoAccount riderTwo = new RapidoAccount();
		     riderTwo.setRiderId(302);
			 riderTwo.setRiderName("Deepa");
			 riderTwo.setEmail("deepa@gmail.com");
			 riderTwo.setPickupLocation("Banashankari");
			 riderTwo.setDropLocation("Jayanagar");
			 riderTwo.setBikeType("Bike Lite");
			 riderTwo.setFare(70);
			 
			 ref = rapido.createRapidoAccount(riderTwo);
			 System.out.println(ref);
			 rapido.getRideDetails();
			 
			 
		 RapidoAccount riderThree = new RapidoAccount();
		     riderThree.setRiderId(303);
			 riderThree.setRiderName("Kiran");
			 riderThree.setEmail("kiran@gmail.com");
			 riderThree.setPickupLocation("Hebbal");
			 riderThree.setDropLocation("Yelahanka");
			 riderThree.setBikeType("Bike");
			 riderThree.setFare(85);
			 
			 ref = rapido.createRapidoAccount(riderThree);
			 System.out.println(ref);
			 rapido.getRideDetails();
			 
			 
		 RapidoAccount riderFour = new RapidoAccount();
		     riderFour.setRiderId(304);
			 riderFour.setRiderName("Nisha");
			 riderFour.setEmail("nisha@gmail.com");
			 riderFour.setPickupLocation("BTM Layout");
			 riderFour.setDropLocation("Silk Board");
			 riderFour.setBikeType("Bike Plus");
			 riderFour.setFare(95);
			 
			 ref = rapido.createRapidoAccount(riderFour);
			 System.out.println(ref);
			 rapido.getRideDetails();
			 
			 
		 RapidoAccount riderFive = new RapidoAccount();
		     riderFive.setRiderId(305);
			 riderFive.setRiderName("Rohit");
			 riderFive.setEmail("rohit@gmail.com");
			 riderFive.setPickupLocation("Whitefield");
			 riderFive.setDropLocation("Marathahalli");
			 riderFive.setBikeType("Bike");
			 riderFive.setFare(110);
			 
			 ref = rapido.createRapidoAccount(riderFive);
			 System.out.println(ref);
			 rapido.getRideDetails();
	 }
}