class HospitalExecutor{
   public static void main(String[] hospitals){
      Hospital hospital = new Hospital();
	  hospital.hospitalId = 1;
	  hospital.hospitalName = "Sparsh";
	  hospital.hospitalAddress = "Banglore";
	  
	  Doctor doctor = new Doctor();
	  doctor.doctorName = "Dr. Krishna";
	  doctor.doctorRole = "Chairman";
	  doctor.specialization = "Dermotologist";
	  doctor.experience = "20 years";
	  doctor.fees = 2000;
	  hospital.doctor = doctor;
	  
	  Hospital hospital1 = new Hospital();
	  hospital1.hospitalId = 2;
	  hospital1.hospitalName = "Jayadeva";
	  hospital1.hospitalAddress = "Banglore";
	  
	  Doctor doctor1 = new Doctor();
	  doctor1.doctorName = "Dr. Ram";
	  doctor1.doctorRole = "Assosiate";
	  doctor1.specialization = "Gynacologist";
	  doctor1.experience = "15 years";
	  doctor1.fees = 2000;
	  hospital1.doctor = doctor1;
	  
	  Hospital hospital2 = new Hospital();
	  hospital2.hospitalId = 3;
	  hospital2.hospitalName = "Fortis";
	  hospital2.hospitalAddress = "Banglore";
	  
	  Doctor doctor2 = new Doctor();
	  doctor2.doctorName = "Dr. Radha";
	  doctor2.doctorRole = "Assosiate";
	  doctor2.specialization = "Dentist";
	  doctor2.experience = "10 years";
	  doctor2.fees = 1500;
	  hospital2.doctor = doctor2;
	  
	  Hospital hospital3 = new Hospital();
	  hospital3.hospitalId = 4;
	  hospital3.hospitalName = "Janapriya";
	  hospital3.hospitalAddress = "Banglore";
	  
	  Doctor doctor3 = new Doctor();
	  doctor3.doctorName = "Dr. Kavitha";
	  doctor3.doctorRole = "Assosiate";
	  doctor3.specialization = "Neurologist";
	  doctor3.experience = "25 years";
	  doctor3.fees = 2500;
	  hospital3.doctor = doctor3;
	  
	  Hospital hospital4 = new Hospital();
	  hospital4.hospitalId = 5;
	  hospital4.hospitalName = "ESI";
	  hospital4.hospitalAddress = "Rajajinagar";
	  
	  Doctor doctor4 = new Doctor();
	  doctor4.doctorName = "Dr. Keshav";
	  doctor4.doctorRole = "Chairman";
	  doctor4.specialization = "Genral";
	  doctor4.experience = "10 years";
	  doctor4.fees = 500;
	  hospital4.doctor = doctor4;
	  
	  hospital.getHospitalDetails();
	  hospital1.getHospitalDetails();
	  hospital2.getHospitalDetails();
	  hospital3.getHospitalDetails();
	  hospital4.getHospitalDetails();
   
   }
}