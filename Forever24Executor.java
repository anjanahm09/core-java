class Forever24Executor {
    public static void main(String[] args) {

        boolean created = Forever24.createCloth("Forever24","T-Shirt","Women","L","Black",
                799,"Cotton","Printed",true,50,"Summer","India");

        if (created) {
            System.out.println("Cloth created successfully");
        } else {
            System.out.println("Cloth creation failed");
        }

        Forever24.getCloth();
    }
}