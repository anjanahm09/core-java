class ProjectorExecutor {

    public static void main(String[] projector) {

        double price = Projector.getPrice();
        String brand = Projector.getBrand();
        String manufacturer = Projector.getManufacturer();
        String brightness = Projector.getBrightness();
        String resolution = Projector.getResolution();
        String contrast = Projector.getContrastRatio();
        String lamp = Projector.getLampLife();
        String connectivity = Projector.getConnectivity();
        String size = Projector.getProjectionSize();

        System.out.println("Projector Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Brightness: " + brightness);
        System.out.println("Resolution: " + resolution);
        System.out.println("Contrast Ratio: " + contrast);
        System.out.println("Lamp Life: " + lamp);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Projection Size: " + size);
        System.out.println("Price: ₹" + price);
    }
}