class DroneExecutor {

    public static void main(String[] drone) {

        double price = Drone.getPrice();
        String brand = Drone.getBrand();
        String manufacturer = Drone.getManufacturer();
        String camera = Drone.getCameraResolution();
        String flight = Drone.getFlightTime();
        String range = Drone.getMaxRange();
        String gps = Drone.getGPS();
        String sensors = Drone.getObstacleSensors();
        String weight = Drone.getWeight();

        System.out.println("Drone Details.........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Camera Resolution: " + camera);
        System.out.println("Flight Time: " + flight);
        System.out.println("Max Range: " + range);
        System.out.println("GPS: " + gps);
        System.out.println("Obstacle Sensors: " + sensors);
        System.out.println("Weight: " + weight);
        System.out.println("Price: ₹" + price);
    }
}