class WashingMachine {
    static boolean isWashing;

    static boolean onOrOff() {
        if (isWashing == false) {
            isWashing = true;
            System.out.println("The washing machine started washing");
        } else {
            isWashing = false;
            System.out.println("The washing machine stopped");
        }
        return isWashing;
    }
}

