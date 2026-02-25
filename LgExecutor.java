class LgExecutor {
    public static void main(String[] args) {

        boolean created = Lg.createRefrigerator("LG","GL-B257HDSY",55000,260,
                2,"Silver",true,1,"5 Star",true);

        if (created) {
            System.out.println("Refrigerator created successfully");
        } else {
            System.out.println("Creation failed");
        }

        Lg.getRefrigeratorDetails();
    }
}