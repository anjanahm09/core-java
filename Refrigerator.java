class Refrigerator {

    static boolean isRunning = false;
    static int currentTemperature = 3; 
    static int minTemperature = 1;
    static int maxTemperature = 7;

    static boolean onOrOff() {

        if (!isRunning) {
            isRunning = true;
            System.out.println("The refrigerator is turned ON");
        } else {
            isRunning = false;
            System.out.println("The refrigerator is turned OFF");
        }

        return isRunning;
    }

    public static void increaseTemperature() {

        if (isRunning) {

            if (currentTemperature < maxTemperature) {
                currentTemperature++;
                System.out.println("Current Temperature : " + currentTemperature + "°C");
            } else {
                System.out.println("Maximum temperature reached...");
            }

        } else {
            System.out.println("Please turn ON the refrigerator first!");
        }
    }

    public static void decreaseTemperature() {

        if (isRunning) {

            if (currentTemperature > minTemperature) {
                currentTemperature--;
                System.out.println("Current Temperature : " + currentTemperature + "°C");
            } else {
                System.out.println("Minimum temperature reached...");
            }

        } else {
            System.out.println("Please turn ON the refrigerator first!");
        }
    }
}