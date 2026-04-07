class UberRunner{
     
	 public static void main(String[] account){
		 
		 Uber uber = new Uber();
		 
		 UberAccount riderOne = new UberAccount();
		     riderOne.setRiderId(1);
			 riderOne.setRiderName("Anjana");
			 riderOne.setEmail("anjana@gmail.com");
			 riderOne.setPickupLocation("Indiranagar");
			 riderOne.setDropLocation("MG Road");
			 riderOne.setRideType("UberGo");
			 riderOne.setFare(180);
			 
			 boolean ref = uber.createUberAccount(riderOne);
			 System.out.println(ref);
			 uber.getRideDetails();
			 
			 
		 UberAccount riderTwo = new UberAccount();
		     riderTwo.setRiderId(2);
			 riderTwo.setRiderName("Mithun");
			 riderTwo.setEmail("mithun@gmail.com");
			 riderTwo.setPickupLocation("Whitefield");
			 riderTwo.setDropLocation("Electronic City");
			 riderTwo.setRideType("UberX");
			 riderTwo.setFare(350);
			 
			 ref = uber.createUberAccount(riderTwo);
			 System.out.println(ref);
			 uber.getRideDetails();
			 
			 
		 UberAccount riderThree = new UberAccount();
		     riderThree.setRiderId(3);
			 riderThree.setRiderName("Raj");
			 riderThree.setEmail("raj@gmail.com");
			 riderThree.setPickupLocation("Yelahanka");
			 riderThree.setDropLocation("Hebbal");
			 riderThree.setRideType("Uber Auto");
			 riderThree.setFare(120);
			 
			 ref = uber.createUberAccount(riderThree);
			 System.out.println(ref);
			 uber.getRideDetails();
			 
			 
		 UberAccount riderFour = new UberAccount();
		     riderFour.setRiderId(4);
			 riderFour.setRiderName("Disha");
			 riderFour.setEmail("disha@gmail.com");
			 riderFour.setPickupLocation("BTM");
			 riderFour.setDropLocation("Koramangala");
			 riderFour.setRideType("UberGo");
			 riderFour.setFare(160);
			 
			 ref = uber.createUberAccount(riderFour);
			 System.out.println(ref);
			 uber.getRideDetails();
			 
			 
		 UberAccount riderFive = new UberAccount();
		     riderFive.setRiderId(5);
			 riderFive.setRiderName("Ram");
			 riderFive.setEmail("ram@gmail.com");
			 riderFive.setPickupLocation("Jayanagar");
			 riderFive.setDropLocation("Banashankari");
			 riderFive.setRideType("UberXL");
			 riderFive.setFare(220);
			 
			 ref = uber.createUberAccount(riderFive);
			 System.out.println(ref);
			 uber.getRideDetails();
	 }
}