class ZomatoRunner{
     
	 public static void main(String[] account){
		 
		 Zomato zomato = new Zomato();
		 
		 ZomatoAccount customerOne = new ZomatoAccount();
		     customerOne.setCustomerId(1);
			 customerOne.setCustomerName("Anjana");
			 customerOne.setEmail("anjana@gmail.com");
			 customerOne.setAddress("Bangalore");
			 customerOne.setPhone(6366630421L);
			 customerOne.setRestaurant("Dominos");
			 customerOne.setOrders(3);
			 
			 boolean ref = zomato.createZomatoAccount(customerOne);
			 System.out.println(ref);
			 zomato.getCustomerDetails();
			 
			 
		 ZomatoAccount customerTwo = new ZomatoAccount();
		     customerTwo.setCustomerId(2);
			 customerTwo.setCustomerName("Mithun");
			 customerTwo.setEmail("mithun@gmail.com");
			 customerTwo.setAddress("Mysore");
			 customerTwo.setPhone(9876543211L);
			 customerTwo.setRestaurant("KFC");
			 customerTwo.setOrders(5);
			 
			 ref = zomato.createZomatoAccount(customerTwo);
			 System.out.println(ref);
			 zomato.getCustomerDetails();
			 
			 
		 ZomatoAccount customerThree = new ZomatoAccount();
		     customerThree.setCustomerId(3);
			 customerThree.setCustomerName("Megha");
			 customerThree.setEmail("megha@gmail.com");
			 customerThree.setAddress("Udupi");
			 customerThree.setPhone(6254378926L);
			 customerThree.setRestaurant("Pizza Hut");
			 customerThree.setOrders(2);
			 
			 ref = zomato.createZomatoAccount(customerThree);
			 System.out.println(ref);
			 zomato.getCustomerDetails();
			 
			 
		 ZomatoAccount customerFour = new ZomatoAccount();
		     customerFour.setCustomerId(4);
			 customerFour.setCustomerName("Manoj");
			 customerFour.setEmail("manoj@gmail.com");
			 customerFour.setAddress("Bangalore");
			 customerFour.setPhone(8465739057L);
			 customerFour.setRestaurant("Burger King");
			 customerFour.setOrders(4);
			 
			 ref = zomato.createZomatoAccount(customerFour);
			 System.out.println(ref);
			 zomato.getCustomerDetails();
			 
			 
		 ZomatoAccount customerFive = new ZomatoAccount();
		     customerFive.setCustomerId(5);
			 customerFive.setCustomerName("Lava");
			 customerFive.setEmail("lava@gmail.com");
			 customerFive.setAddress("Mysore");
			 customerFive.setPhone(7453628945L);
			 customerFive.setRestaurant("McDonalds");
			 customerFive.setOrders(6);
			 
			 ref = zomato.createZomatoAccount(customerFive);
			 System.out.println(ref);
			 zomato.getCustomerDetails();
	 
	 }
}