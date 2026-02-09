class UberAccount {

    static void createAccount(String mobile, String city, String password,
    boolean rideUpdates){

        System.out.println("Mobile: " + mobile);
        System.out.println("City: " + city);
        System.out.println("Password: " + password);
        System.out.println("Ride Updates: " + rideUpdates);
    }

    public static void main(String[] args) {
        createAccount("6366630421", "Bangalore", "uber@123",
        true);
    }
}