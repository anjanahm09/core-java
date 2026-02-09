class ZomatoAccount {

    static void createAccount(String mobile, String email, String city,
    boolean offersEnabled){

        System.out.println("Mobile: " + mobile);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);
        System.out.println("Offers Enabled: " + offersEnabled);
    }

    public static void main(String[] args) {
        createAccount("6366630421", "anjana@gmail.com", "Bangalore",
        true);
    }
}