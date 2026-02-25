class CiplaExecutor {
    public static void main(String[] args) {

        boolean created = Cipla.createMedicine("Paracetamol","Cipla",35,"Tablet",10,
                "12-2027",false,"Fever");

        if (created) {
            System.out.println("Medicine created successfully");
        } else {
            System.out.println("Medicine creation failed");
        }

        Cipla.getMedicine();
    }
}