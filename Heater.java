class Heater {

    static boolean isHeating = false;
    static int currentTemperature = 20;   
    static int minTemperature = 15;
    static int maxTemperature = 25;

    static boolean onOrOff() {

        if (!isHeating) {
            isHeating = true;
            System.out.println("The heater is turned ON");
        } else {
            isHeating = false;
            System.out.println("The heater is turned OFF");
        }

        return isHeating;
    }

    public static void increaseTemperature() {

        if (isHeating) {

            if (currentTemperature < maxTemperature) {
                currentTemperature++;
                System.out.println("Current Temperature : " + currentTemperature + "°C");
            } else {
                System.out.println("Maximum temperature reached...");
            }

        } else {
            System.out.println("Please turn ON the heater first!");
        }
    }

    public static void decreaseTemperature() {

        if (isHeating) {

            if (currentTemperature > minTemperature) {
                currentTemperature--;
                System.out.println("Current Temperature : " + currentTemperature + "°C");
            } else {
                System.out.println("Minimum temperature reached...");
            }

        } else {
            System.out.println("Please turn ON the heater first!");
        }
    }
}