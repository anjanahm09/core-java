class MeeshoRunner{
     
	 public static void main(String[] account){
		 
		 Meesho meesho = new Meesho();
		 
		 MeeshoAccount sellerOne = new MeeshoAccount();
		     sellerOne.setSellerId(701);
			 sellerOne.setSellerName("Anjana");
			 sellerOne.setEmail("anjana@gmail.com");
			 sellerOne.setCity("Banglore");
			 sellerOne.setProduct("Women Kurti");
			 sellerOne.setQuantity(5);
			 sellerOne.setPrice(1500);
			 
			 boolean ref = meesho.createMeeshoAccount(sellerOne);
			 System.out.println(ref);
			 meesho.getOrderDetails();
			 
			 
		 MeeshoAccount sellerTwo = new MeeshoAccount();
		     sellerTwo.setSellerId(702);
			 sellerTwo.setSellerName("Divya");
			 sellerTwo.setEmail("divya@gmail.com");
			 sellerTwo.setCity("Lucknow");
			 sellerTwo.setProduct("Handbags");
			 sellerTwo.setQuantity(3);
			 sellerTwo.setPrice(900);
			 
			 ref = meesho.createMeeshoAccount(sellerTwo);
			 System.out.println(ref);
			 meesho.getOrderDetails();
			 
			 
		 MeeshoAccount sellerThree = new MeeshoAccount();
		     sellerThree.setSellerId(703);
			 sellerThree.setSellerName("Harish");
			 sellerThree.setEmail("harish@gmail.com");
			 sellerThree.setCity("Mysore");
			 sellerThree.setProduct("T-Shirts");
			 sellerThree.setQuantity(6);
			 sellerThree.setPrice(1200);
			 
			 ref = meesho.createMeeshoAccount(sellerThree);
			 System.out.println(ref);
			 meesho.getOrderDetails();
			 
			 
		 MeeshoAccount sellerFour = new MeeshoAccount();
		     sellerFour.setSellerId(704);
			 sellerFour.setSellerName("Sneha");
			 sellerFour.setEmail("sneha@gmail.com");
			 sellerFour.setCity("Hassan");
			 sellerFour.setProduct("Saree");
			 sellerFour.setQuantity(2);
			 sellerFour.setPrice(2000);
			 
			 ref = meesho.createMeeshoAccount(sellerFour);
			 System.out.println(ref);
			 meesho.getOrderDetails();
			 
			 
		 MeeshoAccount sellerFive = new MeeshoAccount();
		     sellerFive.setSellerId(705);
			 sellerFive.setSellerName("Vikram");
			 sellerFive.setEmail("vikram@gmail.com");
			 sellerFive.setCity("Udupi");
			 sellerFive.setProduct("Shoes");
			 sellerFive.setQuantity(4);
			 sellerFive.setPrice(2800);
			 
			 ref = meesho.createMeeshoAccount(sellerFive);
			 System.out.println(ref);
			 meesho.getOrderDetails();
	 }
}