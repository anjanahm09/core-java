class SwiggyAccount {

    static void createAccount(String name, String mobile, String location,
    boolean deliveryUpdates){

        System.out.println("Name: " + name);
        System.out.println("Mobile: " + mobile);
        System.out.println("Location: " + location);
        System.out.println("Delivery Updates: " + deliveryUpdates);
    }

    public static void main(String[] args) {
        createAccount("Anjana", "6366630421", "Bangalore",
        true);
    }
}