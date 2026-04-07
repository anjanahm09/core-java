class InstagramRunner{
     
	 public static void main(String[] account){
	   
		 
		 Instagram instagram = new Instagram();
		 
		 UserProfile userOne = new UserProfile();
		     userOne.setUserId(1);
			 userOne.setUserName("Anjana");
			 userOne.setEmail("anjana@gmail.com");
			 userOne.setAge(22);
			 userOne.setPhone(6366630421L);
			 userOne.setCountry("India");
			 userOne.setFollowers(500);
			 
			 boolean ref = instagram.createUserProfile(userOne);
			 System.out.println(ref);
			 instagram.getUserDetails();
			 
			 
		 UserProfile userTwo = new UserProfile();
		     userTwo.setUserId(2);
			 userTwo.setUserName("Mithun");
			 userTwo.setEmail("mithun@gmail.com");
			 userTwo.setAge(18);
			 userTwo.setPhone(9876543211L);
			 userTwo.setCountry("India");
			 userTwo.setFollowers(200);
			 
			 ref = instagram.createUserProfile(userTwo);
			 System.out.println(ref);
			 instagram.getUserDetails();
			 
			 
		 UserProfile userThree = new UserProfile();
		     userThree.setUserId(3);
			 userThree.setUserName("Kavitha");
			 userThree.setEmail("kavitha@gmail.com");
			 userThree.setAge(43);
			 userThree.setPhone(7635826822L);
			 userThree.setCountry("India");
			 userThree.setFollowers(100);
			 
			 ref = instagram.createUserProfile(userThree);
			 System.out.println(ref);
			 instagram.getUserDetails();
			 
			 
		 UserProfile userFour = new UserProfile();
		     userFour.setUserId(4);
			 userFour.setUserName("Manju");
			 userFour.setEmail("manju@gmail.com");
			 userFour.setAge(51);
			 userFour.setPhone(9481241247L);
			 userFour.setCountry("India");
			 userFour.setFollowers(150);
			 
			 ref = instagram.createUserProfile(userFour);
			 System.out.println(ref);
			 instagram.getUserDetails();
			 
			 
		 UserProfile userFive = new UserProfile();
		     userFive.setUserId(5);
			 userFive.setUserName("Suchitra");
			 userFive.setEmail("suchi@gmail.com");
			 userFive.setAge(29);
			 userFive.setPhone(7829097823L);
			 userFive.setCountry("India");
			 userFive.setFollowers(250);
			 
			 ref = instagram.createUserProfile(userFive);
			 System.out.println(ref);
			 instagram.getUserDetails();
	 
	 }
}