class FacebookRunner{
     
	 public static void main(String[] account){
	     System.out.println("Main Started");
		 
		 Facebook facebook = new Facebook();
		 
		 UserAccount userAccountOne = new UserAccount();
		     userAccountOne.setUserId(1);
			 userAccountOne.setUserName("Anjana");
			 userAccountOne.setEmail("anjanahm7@gmail.com");
			 
			 boolean ref = facebook.createUserAccount(userAccountOne);
			 System.out.println(ref);
			 
			 facebook.getUserDetails();
			 
			 
			 UserAccount userAccountTwo = new UserAccount();
		     userAccountTwo.setUserId(2);
			 userAccountTwo.setUserName("Mithun");
			 userAccountTwo.setEmail("mithunhm20@gmail.com");
			 
			  ref = facebook.createUserAccount(userAccountTwo);
			 System.out.println(ref);
			 
			 facebook.getUserDetails();
			 
	 
	 }
}