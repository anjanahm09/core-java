class Cipla {

    static String medicineName;
    static String manufacturer;
    static double price;
    static String dosageForm;        
    static int quantity;             
    static String expiryDate;
    static boolean isPrescriptionRequired;
    static String diseaseUsedFor;

    public static boolean createMedicine(String name, String manu, double pr,
                                          String form, int qty, String exp,
                                          boolean prescription, String disease) {

        boolean isMedicineCreated = false;

        boolean isNameValid = false;
        boolean isManuValid = false;
        boolean isPriceValid = false;
        boolean isFormValid = false;
        boolean isQuantityValid = false;
        boolean isExpiryValid = false;
        boolean isDiseaseValid = false;

        if (name != null && !name.isEmpty()) {
            medicineName = name;
            isNameValid = true;
        } else {
            System.out.println("Medicine name not valid");
        }

        if (manu != null && !manu.isEmpty()) {
            manufacturer = manu;
            isManuValid = true;
        } else {
            System.out.println("Manufacturer not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (form != null && !form.isEmpty()) {
            dosageForm = form;
            isFormValid = true;
        } else {
            System.out.println("Dosage form not valid");
        }

        if (qty > 0) {
            quantity = qty;
            isQuantityValid = true;
        } else {
            System.out.println("Quantity not valid");
        }

        if (exp != null && !exp.isEmpty()) {
            expiryDate = exp;
            isExpiryValid = true;
        } else {
            System.out.println("Expiry date not valid");
        }

        isPrescriptionRequired = prescription;

        if (disease != null && !disease.isEmpty()) {
            diseaseUsedFor = disease;
            isDiseaseValid = true;
        } else {
            System.out.println("Disease field not valid");
        }

        if (isNameValid && isManuValid && isPriceValid && isFormValid &&
            isQuantityValid && isExpiryValid && isDiseaseValid) {
            isMedicineCreated = true;
        }

        return isMedicineCreated;
    }

    public static void getMedicine() {
        System.out.println("Fetching Medicine Details...........");
        System.out.println("Medicine Name : " + medicineName);
        System.out.println("Manufacturer : " + manufacturer);
        System.out.println("Price : " + price);
        System.out.println("Dosage Form : " + dosageForm);
        System.out.println("Quantity : " + quantity);
        System.out.println("Expiry Date : " + expiryDate);
        System.out.println("Prescription Required : " + isPrescriptionRequired);
        System.out.println("Used For : " + diseaseUsedFor);
    }
}