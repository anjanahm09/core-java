class SwiggyRunner{
     
	 public static void main(String[] account){
		 
		 Swiggy swiggy = new Swiggy();
		 
		 SwiggyAccount customerOne = new SwiggyAccount();
		     customerOne.setCustomerId(601);
			 customerOne.setCustomerName("Prakash");
			 customerOne.setEmail("prakash@gmail.com");
			 customerOne.setCity("Coimbatore");
			 customerOne.setRestaurant("A2B");
			 customerOne.setFoodItem("Masala Dosa");
			 customerOne.setBillAmount(180);
			 
			 boolean ref = swiggy.createSwiggyAccount(customerOne);
			 System.out.println(ref);
			 swiggy.getOrderDetails();
			 
			 
		 SwiggyAccount customerTwo = new SwiggyAccount();
		     customerTwo.setCustomerId(602);
			 customerTwo.setCustomerName("Keerthi");
			 customerTwo.setEmail("keerthi@gmail.com");
			 customerTwo.setCity("Banglore");
			 customerTwo.setRestaurant("Dominos");
			 customerTwo.setFoodItem("Veg Pizza");
			 customerTwo.setBillAmount(320);
			 
			 ref = swiggy.createSwiggyAccount(customerTwo);
			 System.out.println(ref);
			 swiggy.getOrderDetails();
			 
			 
		 SwiggyAccount customerThree = new SwiggyAccount();
		     customerThree.setCustomerId(603);
			 customerThree.setCustomerName("Suresh");
			 customerThree.setEmail("suresh@gmail.com");
			 customerThree.setCity("Madurai");
			 customerThree.setRestaurant("KFC");
			 customerThree.setFoodItem("Chicken Bucket");
			 customerThree.setBillAmount(540);
			 
			 ref = swiggy.createSwiggyAccount(customerThree);
			 System.out.println(ref);
			 swiggy.getOrderDetails();
			 
			 
		 SwiggyAccount customerFour = new SwiggyAccount();
		     customerFour.setCustomerId(604);
			 customerFour.setCustomerName("Anitha");
			 customerFour.setEmail("anitha@gmail.com");
			 customerFour.setCity("Delhi");
			 customerFour.setRestaurant("Saravana Bhavan");
			 customerFour.setFoodItem("Meals");
			 customerFour.setBillAmount(220);
			 
			 ref = swiggy.createSwiggyAccount(customerFour);
			 System.out.println(ref);
			 swiggy.getOrderDetails();
			 
			 
		 SwiggyAccount customerFive = new SwiggyAccount();
		     customerFive.setCustomerId(605);
			 customerFive.setCustomerName("Raghu");
			 customerFive.setEmail("raghu@gmail.com");
			 customerFive.setCity("Mysore");
			 customerFive.setRestaurant("Burger King");
			 customerFive.setFoodItem("Veg Burger");
			 customerFive.setBillAmount(150);
			 
			 ref = swiggy.createSwiggyAccount(customerFive);
			 System.out.println(ref);
			 swiggy.getOrderDetails();
	 }
}