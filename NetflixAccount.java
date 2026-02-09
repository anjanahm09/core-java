class NetflixAccount {

    static void createAccount(String email, String password,String confirmPassword, String plan,
    String paymentMethod, boolean autoRenewal){

        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
        System.out.println("Plan: " + plan);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Auto Renewal Enabled: " + autoRenewal);
    }

    public static void main(String[] args) {
        createAccount("anjana@gmail.com", "anjana@123","anjana@123", "Premium",
        "UPI", true);
    }
}