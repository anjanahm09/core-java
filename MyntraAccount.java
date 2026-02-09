class MyntraAccount {

    static void createAccount(String email, String mobile, String password,
    String confirmPassword){

        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
    }

    public static void main(String[] args) {
        createAccount("anjana@gmail.com", "6366630421", "myntra@123",
        "myntra@123");
    }
}