class Printer {

    static boolean isPrinting = false;
    static int currentCopies ;
    static int minCopies ;
    static int maxCopies = 5;

    static boolean onOrOff() {

        if (!isPrinting) {
            isPrinting = true;
            System.out.println("The printer is turned ON");
        } else {
            isPrinting = false;
            System.out.println("The printer is turned OFF");
        }

        return isPrinting;
    }

    public static void increaseCopies() {

        if (isPrinting) {

            if (currentCopies < maxCopies) {
                currentCopies++;
                System.out.println("Current Copies : " + currentCopies);
            } else {
                System.out.println("Maximum copies limit reached...");
            }

        } else {
            System.out.println("Please turn ON the printer first!");
        }
    }

    public static void decreaseCopies() {

        if (isPrinting) {

            if (currentCopies > minCopies) {
                currentCopies--;
                System.out.println("Current Copies : " + currentCopies);
            } else {
                System.out.println("Copies already at minimum...");
            }

        } else {
            System.out.println("Please turn ON the printer first!");
        }
    }
}