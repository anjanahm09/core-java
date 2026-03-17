class Hospital{
   int hospitalId;
   String hospitalName;
   String hospitalAddress;
   Doctor doctor;
   
   public void getHospitalDetails(){
      System.out.println("The hospital Id is "+ this.hospitalId);
	  System.out.println("The hospital name is "+this.hospitalName);
	  System.out.println("The hospital address is "+this.hospitalAddress);
	  this.doctor.getDoctorDetails();
	  System.out.println("..............................");
   }
}