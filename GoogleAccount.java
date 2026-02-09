class GoogleAccount {

    static void createAccount(String email, String firstName, String lastName,
    String password, String confirmPassword, String recoveryEmail, String phoneNumber,
    String dob, String gender){

        System.out.println("Email: " + email);
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
        System.out.println("Recovery Email: " + recoveryEmail);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
    }

    public static void main(String[] args) {
        createAccount("anjanahm7@gmail.com", "Anjana", "Shetty", "anjana@0920", "anjana@0920",
        "anjushetty@gmail.com", "6366630421","09-10-2004", "Female");
    }
}