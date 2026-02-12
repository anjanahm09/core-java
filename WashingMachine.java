class WashingMachine {

    static boolean isWashing = false;
    static int currentLevel = 1;  
    static int minLevel = 1;
    static int maxLevel = 5;

    static boolean onOrOff() {

        if (!isWashing) {
            isWashing = true;
            System.out.println("The washing machine is turned ON");
        } else {
            isWashing = false;
            System.out.println("The washing machine is turned OFF");
        }

        return isWashing;
    }

    public static void increaseLevel() {

        if (isWashing) {

            if (currentLevel < maxLevel) {
                currentLevel++;
                System.out.println("Current Wash Level : " + currentLevel);
            } else {
                System.out.println("Maximum wash level reached...");
            }

        } else {
            System.out.println("Please turn ON the washing machine first!");
        }
    }

    public static void decreaseLevel() {

        if (isWashing) {

            if (currentLevel > minLevel) {
                currentLevel--;
                System.out.println("Current Wash Level : " + currentLevel);
            } else {
                System.out.println("Minimum wash level reached...");
            }

        } else {
            System.out.println("Please turn ON the washing machine first!");
        }
    }
}