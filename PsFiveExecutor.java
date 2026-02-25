class PsFiveExecutor {
    public static void main(String[] args) {

        boolean created = PsFive.createPsFive("Sony","PS5 Slim",54990,
                825,false,2,"White",1);

        if (created) {
            System.out.println("PS5 created successfully");
        } else {
            System.out.println("PS5 creation failed");
        }

        PsFive.getPsFiveDetails();
    }
}