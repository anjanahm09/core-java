class MonitorExecutor {

    public static void main(String[] monitor) {

        double price = Monitor.getPrice();
        String brand = Monitor.getBrand();
        String manufacturer = Monitor.getManufacturer();
        String size = Monitor.getScreenSize();
        String resolution = Monitor.getResolution();
        String panel = Monitor.getPanelType();
        String refresh = Monitor.getRefreshRate();
        String response = Monitor.getResponseTime();
        String ports = Monitor.getPorts();
        String colour = Monitor.getColour();

        System.out.println("Monitor Details............");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Screen Size: " + size);
        System.out.println("Resolution: " + resolution);
        System.out.println("Panel Type: " + panel);
        System.out.println("Refresh Rate: " + refresh);
        System.out.println("Response Time: " + response);
        System.out.println("Ports: " + ports);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}