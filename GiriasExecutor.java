class GiriasExecutor {
    public static void main(String[] args) {

        boolean created = Girias.createWashingMachine("LG","T80SJMB1Z",28000,8,
                "Fully Automatic","Silver",2,false,true,740);

        if (created) {
            System.out.println("Washing Machine created successfully");
        } else {
            System.out.println("Creation failed");
        }

        Girias.getWashingMachineDetails();
    }
}