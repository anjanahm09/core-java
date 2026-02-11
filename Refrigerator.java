class Refrigerator {
    static boolean isRunning;

    static boolean onOrOff() {
        if (isRunning == false) {
            isRunning = true;
            System.out.println("The refrigerator is running");
        } else {
            isRunning = false;
            System.out.println("The refrigerator is turned off");
        }
        return isRunning;
    }
}

