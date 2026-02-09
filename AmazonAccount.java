class AmazonAccount {

    static void createAccount(String name, String mobile,String email, String password,
    String confirmPassword, String address,String country){

        System.out.println("Name: " + name);
        System.out.println("Mobile: " + mobile);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
        System.out.println("Address: " + address);
        System.out.println("Country: " + country);
    }

    public static void main(String[] args) {
        createAccount("Anjana Shetty", "9876543210","anjana@gmail.com", "anjana@123",
        "anjana@123", "Bangalore", "India");
    }
}