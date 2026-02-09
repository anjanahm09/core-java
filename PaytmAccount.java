class PaytmAccount {

    static void createAccount(String mobile, String aadhar, String password,
    String confirmPassword){

        System.out.println("Mobile: " + mobile);
        System.out.println("Aadhar: " + aadhar);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
    }

    public static void main(String[] args) {
        createAccount("6366630421", "1234-5678-9012", "paytm@123",
        "paytm@123");
    }
}