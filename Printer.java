class Printer {
    static boolean isPrinting;

    static boolean onOrOff() {
        if (isPrinting == false) {
            isPrinting = true;
            System.out.println("The printer started printing");
        } else {
            isPrinting = false;
            System.out.println("The printer stopped");
        }
        return isPrinting;
    }
}
