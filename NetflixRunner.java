class NetflixRunner{
     
	 public static void main(String[] account){
		 
		 Netflix netflix = new Netflix();
		 
		 UserSubscription userOne = new UserSubscription();
		     userOne.setUserId(1);
			 userOne.setUserName("Anjana");
			 userOne.setEmail("anjana@gmail.com");
			 userOne.setPlan("Premium");
			 userOne.setPhone(6366630421L);
			 userOne.setCountry("India");
			 userOne.setScreens(4);
			 
			 boolean ref = netflix.createUserSubscription(userOne);
			 System.out.println(ref);
			 netflix.getUserDetails();
			 
			 
		 UserSubscription userTwo = new UserSubscription();
		     userTwo.setUserId(2);
			 userTwo.setUserName("Mithun");
			 userTwo.setEmail("mithun@gmail.com");
			 userTwo.setPlan("Standard");
			 userTwo.setPhone(9876543211L);
			 userTwo.setCountry("India");
			 userTwo.setScreens(2);
			 
			 ref = netflix.createUserSubscription(userTwo);
			 System.out.println(ref);
			 netflix.getUserDetails();
			 
			 
		 UserSubscription userThree = new UserSubscription();
		     userThree.setUserId(3);
			 userThree.setUserName("Lohith");
			 userThree.setEmail("rahul@gmail.com");
			 userThree.setPlan("Basic");
			 userThree.setPhone(6378452793L);
			 userThree.setCountry("India");
			 userThree.setScreens(1);
			 
			 ref = netflix.createUserSubscription(userThree);
			 System.out.println(ref);
			 netflix.getUserDetails();
			 
			 
		 UserSubscription userFour = new UserSubscription();
		     userFour.setUserId(4);
			 userFour.setUserName("Priya");
			 userFour.setEmail("priya@gmail.com");
			 userFour.setPlan("Standard");
			 userFour.setPhone(8273659723L);
			 userFour.setCountry("India");
			 userFour.setScreens(2);
			 
			 ref = netflix.createUserSubscription(userFour);
			 System.out.println(ref);
			 netflix.getUserDetails();
			 
			 
		 UserSubscription userFive = new UserSubscription();
		     userFive.setUserId(5);
			 userFive.setUserName("Amrutha");
			 userFive.setEmail("amrutha@gmail.com");
			 userFive.setPlan("Premium");
			 userFive.setPhone(9276453872L);
			 userFive.setCountry("India");
			 userFive.setScreens(4);
			 
			 ref = netflix.createUserSubscription(userFive);
			 System.out.println(ref);
			 netflix.getUserDetails();
	 
	 }
}