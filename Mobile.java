class Mobile {
    static boolean isActive;

    static boolean onOrOff() {
        if (isActive == false) {
            isActive = true;
            System.out.println("The mobile is switched on");
        } else {
            isActive = false;
            System.out.println("The mobile is switched off");
        }
        return isActive;
    }
}
