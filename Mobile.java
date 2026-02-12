class Mobile {

    static boolean isActive = false;
    static int currentVolume ;
    static int minVolume ;
    static int maxVolume = 5;

    static boolean onOrOff() {

        if (!isActive) {
            isActive = true;
            System.out.println("The mobile is switched ON");
        } else {
            isActive = false;
            System.out.println("The mobile is switched OFF");
        }

        return isActive;
    }

    public static void increaseVolume() {

        if (isActive) {

            if (currentVolume < maxVolume) {
                currentVolume++;
                System.out.println("Current Volume : " + currentVolume);
            } else {
                System.out.println("Maximum volume reached...");
            }

        } else {
            System.out.println("Please switch ON the mobile first!");
        }
    }

    public static void decreaseVolume() {

        if (isActive) {

            if (currentVolume > minVolume) {
                currentVolume--;
                System.out.println("Current Volume : " + currentVolume);
            } else {
                System.out.println("Mobile is already at minimum volume...");
            }

        } else {
            System.out.println("Please switch ON the mobile first!");
        }
    }
}