class TV {

    static boolean isPowered = false;
    static int currentVolume ;
    static int maxVolume = 5;

    static boolean onOrOff() {

        if (isPowered == false) {
            isPowered = true;
            System.out.println("The TV is turned ON");
        } else {
            isPowered = false;
            System.out.println("The TV is turned OFF");
        }

        return isPowered;
    }

    public static void increaseVolume() {

        if (isPowered == true) {

            if (currentVolume < maxVolume) {
                currentVolume++;
                System.out.println("Current Volume : " + currentVolume);
            } else {
                System.out.println("Max volume reached...");
            }

        } else {
            System.out.println("Please turn ON the TV first!");
        }
    }

    public static void decreaseVolume() {

        if (isPowered == true) {

            if (currentVolume > 0) {
                currentVolume--;
                System.out.println("Current Volume : " + currentVolume);
            } else {
                System.out.println("TV is already at minimum volume...");
            }

        } else {
            System.out.println("Please turn ON the TV first!");
        }
    }
}