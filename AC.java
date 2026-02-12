class AC {

    static boolean isCooling = false;
    static int currentTemperature = 24;  
    static int minTemperature = 16;
    static int maxTemperature = 30;

    static boolean onOrOff() {

        if (!isCooling) {
            isCooling = true;
            System.out.println("The AC is turned ON");
        } else {
            isCooling = false;
            System.out.println("The AC is turned OFF");
        }

        return isCooling;
    }

    public static void increaseTemperature() {

        if (isCooling) {

            if (currentTemperature < maxTemperature) {
                currentTemperature++;
                System.out.println("Current Temperature : " + currentTemperature + "°C");
            } else {
                System.out.println("Maximum temperature reached...");
            }

        } else {
            System.out.println("Please turn ON the AC first!");
        }
    }

    public static void decreaseTemperature() {

        if (isCooling) {

            if (currentTemperature > minTemperature) {
                currentTemperature--;
                System.out.println("Current Temperature : " + currentTemperature + "°C");
            } else {
                System.out.println("Minimum temperature reached...");
            }

        } else {
            System.out.println("Please turn ON the AC first!");
        }
    }
}