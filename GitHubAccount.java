class GitHubAccount {

    static void createAccount(String userName, String email, String password,
    String confirmPassword){

        System.out.println("Username: " + userName);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Confirm Password: " + confirmPassword);
    }

    public static void main(String[] args) {
        createAccount("anjana09", "anjana@gmail.com", "github@123",
        "github@123");
    }
}