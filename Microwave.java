class Microwave {

    static boolean isHeating = false;
    static int currentTime ; 
    static int minTime ;
    static int maxTime = 5;

    static boolean onOrOff() {

        if (!isHeating) {
            isHeating = true;
            System.out.println("The microwave is turned ON");
        } else {
            isHeating = false;
            System.out.println("The microwave is turned OFF");
        }

        return isHeating;
    }

    public static void increaseTime() {

        if (isHeating) {

            if (currentTime < maxTime) {
                currentTime++;
                System.out.println("Current Heating Time : " + currentTime + " minutes");
            } else {
                System.out.println("Maximum heating time reached...");
            }

        } else {
            System.out.println("Please turn ON the microwave first!");
        }
    }

    public static void decreaseTime() {

        if (isHeating) {

            if (currentTime > minTime) {
                currentTime--;
                System.out.println("Current Heating Time : " + currentTime + " minutes");
            } else {
                System.out.println("Heating time is already at minimum...");
            }

        } else {
            System.out.println("Please turn ON the microwave first!");
        }
    }
}