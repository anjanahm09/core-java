class FlipkartAccount {

    static void createAccount(String mobile, String password, String confirmPassword,
    String location){

        System.out.println("Mobile: " + mobile);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
        System.out.println("Location: " + location);
    }

    public static void main(String[] args) {
        createAccount("6366630421", "flipkart@123", "flipkart@123",
        "India");
    }
}