class TwitterAccount {

    static void createAccount(String name, String emailOrPhone, String password,
    String userName){

        System.out.println("Name: " + name);
        System.out.println("Email/Phone: " + emailOrPhone);
        System.out.println("Password: " + password);
        System.out.println("Username: " + userName);
    }

    public static void main(String[] args) {
        createAccount("Anjana", "6366630421", "anjana@123",
        "anjana09");
    }
}