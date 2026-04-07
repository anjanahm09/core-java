class PhonePeRunner{
     
	 public static void main(String[] account){
		 
		 PhonePe phonepe = new PhonePe();
		 
		 PhonePeAccount userOne = new PhonePeAccount();
		     userOne.setUserId(401);
			 userOne.setUserName("Amit");
			 userOne.setEmail("amit@gmail.com");
			 userOne.setBankName("SBI");
			 userOne.setMobileNumber(9876512340L);
			 userOne.setUpiId("amit@upi");
			 userOne.setBalance(2500);
			 
			 boolean ref = phonepe.createPhonePeAccount(userOne);
			 System.out.println(ref);
			 phonepe.getUserDetails();
			 
			 
		 PhonePeAccount userTwo = new PhonePeAccount();
		     userTwo.setUserId(402);
			 userTwo.setUserName("Divya");
			 userTwo.setEmail("divya@gmail.com");
			 userTwo.setBankName("HDFC");
			 userTwo.setMobileNumber(9876512341L);
			 userTwo.setUpiId("divya@upi");
			 userTwo.setBalance(4200);
			 
			 ref = phonepe.createPhonePeAccount(userTwo);
			 System.out.println(ref);
			 phonepe.getUserDetails();
			 
			 
		 PhonePeAccount userThree = new PhonePeAccount();
		     userThree.setUserId(403);
			 userThree.setUserName("Naveen");
			 userThree.setEmail("naveen@gmail.com");
			 userThree.setBankName("ICICI");
			 userThree.setMobileNumber(9876512342L);
			 userThree.setUpiId("naveen@upi");
			 userThree.setBalance(1800);
			 
			 ref = phonepe.createPhonePeAccount(userThree);
			 System.out.println(ref);
			 phonepe.getUserDetails();
			 
			 
		 PhonePeAccount userFour = new PhonePeAccount();
		     userFour.setUserId(404);
			 userFour.setUserName("Sanjana");
			 userFour.setEmail("sanjana@gmail.com");
			 userFour.setBankName("Axis Bank");
			 userFour.setMobileNumber(9876512343L);
			 userFour.setUpiId("sanjana@upi");
			 userFour.setBalance(5100);
			 
			 ref = phonepe.createPhonePeAccount(userFour);
			 System.out.println(ref);
			 phonepe.getUserDetails();
			 
			 
		 PhonePeAccount userFive = new PhonePeAccount();
		     userFive.setUserId(405);
			 userFive.setUserName("Tarun");
			 userFive.setEmail("tarun@gmail.com");
			 userFive.setBankName("Canara Bank");
			 userFive.setMobileNumber(9876512344L);
			 userFive.setUpiId("tarun@upi");
			 userFive.setBalance(3000);
			 
			 ref = phonepe.createPhonePeAccount(userFive);
			 System.out.println(ref);
			 phonepe.getUserDetails();
	 }
}