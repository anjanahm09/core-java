class FacebookAccount {

    static void createAccount(String fullName, String emailOrPhone,String password, String dob,
    String gender, String location){

        System.out.println("Full Name: " + fullName);
        System.out.println("Email/Phone: " + emailOrPhone);
        System.out.println("Password: " + password);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Location: " + location);
    }

    public static void main(String[] args) {
        createAccount("Anjana H M", "anjanahm7@gmail.com","anjanahm0920", "09-10-2004","Female", "India");
    }
}