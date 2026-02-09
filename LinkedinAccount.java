class LinkedinAccount {

    static void createAccount(String email, String password, String confirmPassword,
    String firstName, String lastName, String location){

        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Location: " + location);
    }

    public static void main(String[] args) {
        createAccount("anjana@gmail.com", "anjana@123", "anjana@123",
        "Anjana", "Shetty", "India");
    }
}