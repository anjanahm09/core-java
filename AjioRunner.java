class AjioRunner{
     
	 public static void main(String[] account){
		 
		 
		 Ajio ajio = new Ajio();
		 
		 AjioAccount buyerOne = new AjioAccount();
		     buyerOne.setBuyerId(11);
			 buyerOne.setBuyerName("Rakesh");
			 buyerOne.setEmail("rakesh@gmail.com");
			 buyerOne.setCity("Hyderabad");
			 buyerOne.setProduct("Denim Jacket");
			 buyerOne.setSize("L");
			 buyerOne.setPrice(2499);
			 
			 boolean ref = ajio.createAjioAccount(buyerOne);
			 System.out.println(ref);
			 ajio.getOrderDetails();
			 
			 
		 AjioAccount buyerTwo = new AjioAccount();
		     buyerTwo.setBuyerId(12);
			 buyerTwo.setBuyerName("Sneha");
			 buyerTwo.setEmail("sneha@gmail.com");
			 buyerTwo.setCity("Pune");
			 buyerTwo.setProduct("Floral Dress");
			 buyerTwo.setSize("M");
			 buyerTwo.setPrice(1899);
			 
			 ref = ajio.createAjioAccount(buyerTwo);
			 System.out.println(ref);
			 ajio.getOrderDetails();
			 
			 
		 AjioAccount buyerThree = new AjioAccount();
		     buyerThree.setBuyerId(13);
			 buyerThree.setBuyerName("Vikram");
			 buyerThree.setEmail("vikram@gmail.com");
			 buyerThree.setCity("Chennai");
			 buyerThree.setProduct("Casual Shirt");
			 buyerThree.setSize("XL");
			 buyerThree.setPrice(1299);
			 
			 ref = ajio.createAjioAccount(buyerThree);
			 System.out.println(ref);
			 ajio.getOrderDetails();
			 
			 
		 AjioAccount buyerFour = new AjioAccount();
		     buyerFour.setBuyerId(14);
			 buyerFour.setBuyerName("Meera");
			 buyerFour.setEmail("meera@gmail.com");
			 buyerFour.setCity("Kochi");
			 buyerFour.setProduct("Long Skirt");
			 buyerFour.setSize("S");
			 buyerFour.setPrice(999);
			 
			 ref = ajio.createAjioAccount(buyerFour);
			 System.out.println(ref);
			 ajio.getOrderDetails();
			 
			 
		 AjioAccount buyerFive = new AjioAccount();
		     buyerFive.setBuyerId(15);
			 buyerFive.setBuyerName("Siddharth");
			 buyerFive.setEmail("sid@gmail.com");
			 buyerFive.setCity("Ahmedabad");
			 buyerFive.setProduct("Leather Shoes");
			 buyerFive.setSize("42");
			 buyerFive.setPrice(3299);
			 
			 ref = ajio.createAjioAccount(buyerFive);
			 System.out.println(ref);
			 ajio.getOrderDetails();
	 }
}