class Fan {
    static boolean isSpinning;

    static boolean onOrOff() {
        if (isSpinning == false) {
            isSpinning = true;
            System.out.println("The fan is spinning");
        } else {
            isSpinning = false;
            System.out.println("The fan is stopped");
        }
        return isSpinning;
    }
}