class PassportRunner{
     
	 public static void main(String[] account){
		 
		 Passport passport = new Passport();
		 
		 PassportAccount applicantOne = new PassportAccount();
		     applicantOne.setApplicantId(1);
			 applicantOne.setApplicantName("Anjana");
			 applicantOne.setEmail("anjana@gmail.com");
			 applicantOne.setAddress("Bangalore");
			 applicantOne.setPhone(6366630421L);
			 applicantOne.setCountry("India");
			 applicantOne.setPassportType("Normal");
			 
			 boolean ref = passport.createPassportAccount(applicantOne);
			 System.out.println(ref);
			 passport.getApplicantDetails();
			 
			 
		 PassportAccount applicantTwo = new PassportAccount();
		     applicantTwo.setApplicantId(2);
			 applicantTwo.setApplicantName("Mithun");
			 applicantTwo.setEmail("mithun@gmail.com");
			 applicantTwo.setAddress("Beluru");
			 applicantTwo.setPhone(9876543211L);
			 applicantTwo.setCountry("India");
			 applicantTwo.setPassportType("Tatkal");
			 
			 ref = passport.createPassportAccount(applicantTwo);
			 System.out.println(ref);
			 passport.getApplicantDetails();
			 
			 
		 PassportAccount applicantThree = new PassportAccount();
		     applicantThree.setApplicantId(3);
			 applicantThree.setApplicantName("Sachin");
			 applicantThree.setEmail("sachin@gmail.com");
			 applicantThree.setAddress("Hassan");
			 applicantThree.setPhone(7829097823L);
			 applicantThree.setCountry("India");
			 applicantThree.setPassportType("Normal");
			 
			 ref = passport.createPassportAccount(applicantThree);
			 System.out.println(ref);
			 passport.getApplicantDetails();
			 
			 
		 PassportAccount applicantFour = new PassportAccount();
		     applicantFour.setApplicantId(4);
			 applicantFour.setApplicantName("Chandu");
			 applicantFour.setEmail("chandu@gmail.com");
			 applicantFour.setAddress("Mangalore");
			 applicantFour.setPhone(7639287634L);
			 applicantFour.setCountry("India");
			 applicantFour.setPassportType("Tatkal");
			 
			 ref = passport.createPassportAccount(applicantFour);
			 System.out.println(ref);
			 passport.getApplicantDetails();
			 
			 
		 PassportAccount applicantFive = new PassportAccount();
		     applicantFive.setApplicantId(5);
			 applicantFive.setApplicantName("Shwetha");
			 applicantFive.setEmail("shwetha@gmail.com");
			 applicantFive.setAddress("Mysuru");
			 applicantFive.setPhone(85347652832L);
			 applicantFive.setCountry("India");
			 applicantFive.setPassportType("Normal");
			 
			 ref = passport.createPassportAccount(applicantFive);
			 System.out.println(ref);
			 passport.getApplicantDetails();
	 
	 }
}