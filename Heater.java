class Heater {
    static boolean isHeating;

    static boolean onOrOff() {
        if (isHeating == false) {
            isHeating = true;
            System.out.println("The heater is producing heat");
        } else {
            isHeating = false;
            System.out.println("The heater is turned off");
        }
        return isHeating;
    }
}
