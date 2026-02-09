class InstagramAccount {

    static void createAccount(String mobileOrEmail, String fullName, String userName, String password,
    String confirmPassword, String dob){

        System.out.println("Mobile/Email: " + mobileOrEmail);
        System.out.println("Full Name: " + fullName);
        System.out.println("Username: " + userName);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
        System.out.println("Date of Birth: " + dob);
    }

    public static void main(String[] args) {
        createAccount("6366630421", "Anjana Shetty","anjana_09", "anjana@123",
            "anjana@123", "09-10-2004");
    }
}