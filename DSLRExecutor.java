class DSLRExecutor {

    public static void main(String[] camera) {

        double price = DSLR.getPrice();
        String brand = DSLR.getBrand();
        String manufacturer = DSLR.getManufacturer();
        String model = DSLR.getModel();
        String sensor = DSLR.getSensorType();
        String resolution = DSLR.getResolution();
        String iso = DSLR.getISO();
        String video = DSLR.getVideoResolution();
        String autofocus = DSLR.getAutofocusPoints();
        String display = DSLR.getDisplayType();

        System.out.println("DSLR Details........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Sensor Type: " + sensor);
        System.out.println("Resolution: " + resolution);
        System.out.println("ISO Range: " + iso);
        System.out.println("Video Resolution: " + video);
        System.out.println("Autofocus Points: " + autofocus);
        System.out.println("Display Type: " + display);
        System.out.println("Price: ₹" + price);
    }
}