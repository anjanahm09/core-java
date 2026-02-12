class Fan {

    static boolean isSpinning = false;
    static int currentSpeed ;
    static int maxSpeed = 5;

    static boolean onOrOff() {

        if (isSpinning == false) {
            isSpinning = true;
            System.out.println("The fan is turned ON");
        } else {
            isSpinning = false;
            System.out.println("The fan is turned OFF");
        }

        return isSpinning;
    }

    public static void increaseSpeed() {

        System.out.println("increaseSpeed is called");

        if (isSpinning == true) {

            if (currentSpeed < maxSpeed) {
                currentSpeed++;
                System.out.println("Current Speed : " + currentSpeed);
            } else {
                System.out.println("Max speed reached...");
            }

        } else {
            System.out.println("Please turn ON the fan first!");
        }
    }

    public static void decreaseSpeed() {

        System.out.println("decreaseSpeed is called");

        if (isSpinning == true) {

            if (currentSpeed > 0) {
                currentSpeed--;
                System.out.println("Current Speed : " + currentSpeed);
            } else {
                System.out.println("Fan is already at minimum speed...");
            }

        } else {
            System.out.println("Please turn ON the fan first!");
        }
    }
}