class SoundBarExecutor {

    public static void main(String[] bar) {

        double price = SoundBar.getPrice();
        String brand = SoundBar.getBrand();
        String manufacturer = SoundBar.getManufacturer();
        String audio = SoundBar.getAudioOutput();
        String power = SoundBar.getPowerOutput();
        String sub = SoundBar.getSubwoofer();
        String connectivity = SoundBar.getConnectivity();
        String dolby = SoundBar.getDolbySupport();
        String mount = SoundBar.getMountType();

        System.out.println("Sound Bar Details...........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Audio Output: " + audio);
        System.out.println("Power Output: " + power);
        System.out.println("Subwoofer: " + sub);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Dolby Support: " + dolby);
        System.out.println("Mount Type: " + mount);
        System.out.println("Price: ₹" + price);
    }
}