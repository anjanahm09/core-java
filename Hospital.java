class Hospital {

    public static String[] findDoctorsBySpecilization(String specialization) {
        System.out.println("invoked findDoctorsBySpecilization");
		
		if (specialization == "Cardiac Sciences") {
    String[] doctors = {
        "Dr.Rohit","Dr.Ananya","Dr.Karthik","Dr.Pooja","Dr.Sameer",
        "Dr.Divya","Dr.Harish","Dr.Nikita","Dr.Vivek","Dr.Meghana",
        "Dr.Sanjay","Dr.Ritu","Dr.Ashwin","Dr.Lavanya","Dr.Amit"
    };
    System.out.println("Cardiac Sciences doctors are found");
    return doctors;
}

else if (specialization == "Dental Science") {
    String[] doctors = {
        "Dr.Arjun","Dr.Kavya","Dr.Nitin","Dr.Sneha","Dr.Varun",
        "Dr.Deepak","Dr.Anjali","Dr.Sachin","Dr.Mohit","Dr.Rekha",
        "Dr.Ajay","Dr.Sonia","Dr.Rahul","Dr.Priyanka","Dr.Vinod"
    };
    System.out.println("Dental Science doctors are found");
    return doctors;
}

else if (specialization == "Dermatology") {
    String[] doctors = {
        "Dr.Sunil","Dr.Manjula","Dr.Akash","Dr.Preeti","Dr.Vikas",
        "Dr.Nisha","Dr.Rajeev","Dr.Smita","Dr.Abhay","Dr.Shruthi",
        "Dr.Kiran","Dr.Renu","Dr.Divakar","Dr.Swati","Dr.Komal"
    };
    System.out.println("Dermatology doctors are found");
    return doctors;
}

else if (specialization == "Diabetology/Endocrinology") {
    String[] doctors = {
        "Dr.Mohan","Dr.Anjali","Dr.Rohit","Dr.Sneha","Dr.Sachin",
        "Dr.Naveena","Dr.Ashwin","Dr.Kavita","Dr.Sunita","Dr.Varun",
        "Dr.Pranav","Dr.Abhay","Dr.Smitha","Dr.Rajesh","Dr.Megha"
    };
    System.out.println("Diabetology doctors are found");
    return doctors;
}

else if (specialization == "ENT") {
    String[] doctors = {
        "Dr.Harish","Dr.Abhishek","Dr.Rahul","Dr.Pooja","Dr.Vivek",
        "Dr.Nitin","Dr.Karthik","Dr.Sonia","Dr.Manoj","Dr.Akshay",
        "Dr.Sanjana","Dr.Rakesh","Dr.Amit","Dr.Shravan","Dr.Divya"
    };
    System.out.println("ENT doctors are found");
    return doctors;
}

else if (specialization == "Emergency and Trauma") {
    String[] doctors = {
        "Dr.Prakash","Dr.Arun","Dr.Naveen","Dr.Kavya","Dr.Sachin",
        "Dr.Gaurav","Dr.Rajesh","Dr.Divya","Dr.Ashok","Dr.Smitha",
        "Dr.Mahesh","Dr.Surabhi","Dr.Anand","Dr.Ritu","Dr.Harsha"
    };
    System.out.println("Emergency doctors are found");
    return doctors;
}

else if (specialization == "Foetal Medicine") {
    String[] doctors = {
        "Dr.Geetha","Dr.Anil","Dr.Priya","Dr.Rakesh","Dr.Nisha",
        "Dr.Amit","Dr.Savitha","Dr.Deepak","Dr.Smita","Dr.Kiran",
        "Dr.Vinay","Dr.Rohini","Dr.Ashwin","Dr.Lavanya","Dr.Suresh"
    };
    System.out.println("Foetal Medicine doctors are found");
    return doctors;
}

else if (specialization == "Gastroenterology and Hepatobiliary Sciences") {
    String[] doctors = {
        "Dr.Satish","Dr.Anupama","Dr.Rajiv","Dr.Sanjana","Dr.Ashok",
        "Dr.Meena","Dr.Hemant","Dr.Naveen","Dr.Suresh","Dr.Abhilash",
        "Dr.Komal","Dr.Pankaj","Dr.Divakar","Dr.Ritu","Dr.Ajay"
    };
    System.out.println("Gastroenterology doctors are found");
    return doctors;
}

else if (specialization == "Pulmonology") {
    String[] doctors = {
        "Dr.Rohit","Dr.Ananya","Dr.Karthik","Dr.Pooja","Dr.Sameer",
        "Dr.Divya","Dr.Harish","Dr.Nikita","Dr.Vivek","Dr.Meghana",
        "Dr.Sanjay","Dr.Ritu","Dr.Ashwin","Dr.Lavanya","Dr.Amit"
    };
    System.out.println("Pulmonology doctors are found");
    return doctors;
}

else if (specialization == "Radiology") {
    String[] doctors = {
        "Dr.Arjun","Dr.Kavita","Dr.Rakesh","Dr.Sneha","Dr.Nitin",
        "Dr.Priyanka","Dr.Varun","Dr.Deepak","Dr.Anjali","Dr.Sachin",
        "Dr.Mohit","Dr.Rekha","Dr.Ajay","Dr.Sonia","Dr.Rahul"
    };
    System.out.println("Radiology doctors are found");
    return doctors;
}

else if (specialization == "Rheumatology") {
    String[] doctors = {
        "Dr.Sunil","Dr.Manjula","Dr.Akash","Dr.Preeti","Dr.Vikas",
        "Dr.Nisha","Dr.Rajeev","Dr.Smita","Dr.Abhay","Dr.Shruthi",
        "Dr.Kiran","Dr.Renu","Dr.Amitabh","Dr.Divakar","Dr.Swati"
    };
    System.out.println("Rheumatology doctors are found");
    return doctors;
}

else if (specialization == "Support Specialties") {
    String[] doctors = {
        "Dr.Suresh","Dr.Anil","Dr.Ramya","Dr.Pallavi","Dr.Kishore",
        "Dr.Vinod","Dr.Madhavi","Dr.Hemant","Dr.Swati","Dr.Ajay",
        "Dr.Deepa","Dr.Rahul","Dr.Meena","Dr.Karthik","Dr.Santosh"
    };
    System.out.println("Support Specialties doctors are found");
    return doctors;
}

else if (specialization == "Thoracic Surgery") {
    String[] doctors = {
        "Dr.Prakash","Dr.Arun","Dr.Naveen","Dr.Kavya","Dr.Sachin",
        "Dr.Gaurav","Dr.Rajesh","Dr.Divya","Dr.Ashok","Dr.Smitha",
        "Dr.Mahesh","Dr.Surabhi","Dr.Anand","Dr.Ritu","Dr.Harsha"
    };
    System.out.println("Thoracic Surgery doctors are found");
    return doctors;
}

else if (specialization == "Transfusion Medicine") {
    String[] doctors = {
        "Dr.Sudhir","Dr.Neha","Dr.Priyanka","Dr.Amit","Dr.Ramesh",
        "Dr.Kavitha","Dr.Sanjay","Dr.Deepa","Dr.Vikram","Dr.Rajiv",
        "Dr.Latha","Dr.Suresh","Dr.Anita","Dr.Kiran","Dr.Ajay"
    };
    System.out.println("Transfusion Medicine doctors are found");
    return doctors;
}

else if (specialization == "Urology") {
    String[] doctors = {
        "Dr.Harish","Dr.Abhishek","Dr.Rahul","Dr.Pooja","Dr.Vivek",
        "Dr.Nitin","Dr.Karthik","Dr.Sonia","Dr.Manoj","Dr.Akshay",
        "Dr.Sanjana","Dr.Rakesh","Dr.Amit","Dr.Shravan","Dr.Divya"
    };
    System.out.println("Urology doctors are found");
    return doctors;
}

else if (specialization == "Endocrine Surgery") {
    String[] doctors = {
        "Dr.Mohan","Dr.Anjali","Dr.Rohit","Dr.Sneha","Dr.Sachin",
        "Dr.Naveena","Dr.Ashwin","Dr.Kavita","Dr.Sunita","Dr.Varun",
        "Dr.Pranav","Dr.Abhay","Dr.Smitha","Dr.Rajesh","Dr.Megha"
    };
    System.out.println("Endocrine Surgery doctors are found");
    return doctors;
}

else if (specialization == "Vascular Surgery") {
    String[] doctors = {
        "Dr.Raghav","Dr.Deepak","Dr.Kiran","Dr.Preeti","Dr.Ajay",
        "Dr.Divya","Dr.Suraj","Dr.Manjunath","Dr.Ritu","Dr.Anand",
        "Dr.Vikram","Dr.Nikhil","Dr.Swati","Dr.Ram","Dr.Kavya"
    };
    System.out.println("Vascular Surgery doctors are found");
    return doctors;
}

else if (specialization == "Liver Transplant and Hepatobiliary Sciences") {
    String[] doctors = {
        "Dr.Satish","Dr.Anupama","Dr.Rajiv","Dr.Sanjana","Dr.Ashok",
        "Dr.Meena","Dr.Hemant","Dr.Naveen","Dr.Suresh","Dr.Abhilash",
        "Dr.Komal","Dr.Pankaj","Dr.Divakar","Dr.Ritu","Dr.Ajay"
    };
    System.out.println("Liver Transplant doctors are found");
    return doctors;
}

else if (specialization == "Palliative Medicine") {
    String[] doctors = {
        "Dr.Geetha","Dr.Anil","Dr.Priya","Dr.Rakesh","Dr.Nisha",
        "Dr.Amit","Dr.Savitha","Dr.Deepak","Dr.Smita","Dr.Kiran",
        "Dr.Vinay","Dr.Rohini","Dr.Ashwin","Dr.Lavanya","Dr.Suresh"
    };
    System.out.println("Palliative Medicine doctors are found");
    return doctors;
}

else if (specialization == "Medical Genetics") {
    String[] doctors = {
        "Dr.Kalpana","Dr.Rahul","Dr.Sonia","Dr.Abhishek","Dr.Pooja",
        "Dr.Nitin","Dr.Divya","Dr.Megha","Dr.Amit","Dr.Sachin",
        "Dr.Karthik","Dr.Anita","Dr.Sunil","Dr.Harsha","Dr.Renu"
    };
    System.out.println("Medical Genetics doctors are found");
    return doctors;
}

else if (specialization == "Pain and Palliative Medicine") {
    String[] doctors = {
        "Dr.Ramesh","Dr.Naveena","Dr.Priyanka","Dr.Suraj","Dr.Manjula",
        "Dr.Abhay","Dr.Swati","Dr.Kishore","Dr.Anjali","Dr.Harish",
        "Dr.Vikram","Dr.Deepa","Dr.Ajay","Dr.Kavitha","Dr.Ritu"
    };
    System.out.println("Pain and Palliative Medicine doctors are found");
    return doctors;
}

else if (specialization == "Geriatric Medicine") {
    String[] doctors = {
        "Dr.Sudesh","Dr.Asha","Dr.Ravi","Dr.Meena","Dr.Satya",
        "Dr.Vivek","Dr.Suma","Dr.Anand","Dr.Rajni","Dr.Kiran",
        "Dr.Mahesh","Dr.Sneha","Dr.Harsha","Dr.Latha","Dr.Pankaj"
    };
    System.out.println("Geriatric Medicine doctors are found");
    return doctors;
}

else if (specialization == "Critical Care") {
    String[] doctors = {
        "Dr.Ajay","Dr.Deepa","Dr.Rohit","Dr.Pooja","Dr.Naveen",
        "Dr.Sachin","Dr.Divya","Dr.Vikas","Dr.Anita","Dr.Hemant",
        "Dr.Karthik","Dr.Renu","Dr.Sunil","Dr.Praveen","Dr.Komal"
    };
    System.out.println("Critical Care doctors are found");
    return doctors;
}

else if (specialization == "Nuclear Medicine") {
    String[] doctors = {
        "Dr.Sanjay","Dr.Kavya","Dr.Amit","Dr.Nisha","Dr.Rajesh",
        "Dr.Vinod","Dr.Anjali","Dr.Manoj","Dr.Sonia","Dr.Rakesh",
        "Dr.Ashwin","Dr.Preeti","Dr.Nikhil","Dr.Shruthi","Dr.Abhay"
    };
    System.out.println("Nuclear Medicine doctors are found");
    return doctors;
        }
        else {
				System.out.println(specialization + " not found here");
			}

            return null;
        }


        public static void getDoctors(String[] doctors) {
           
            System.out.println("fetching doctors....");
			 System.out.println("--------------------------------");
            for (String doctor : doctors) {
                System.out.println(doctor);

            }
           
            System.out.println("Above are the doctors List");
			 System.out.println("--------------------------------");
        }


    }
