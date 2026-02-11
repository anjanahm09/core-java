class Microwave {
    static boolean isHeating;

    static boolean onOrOff() {
        if (isHeating == false) {
            isHeating = true;
            System.out.println("The microwave started heating");
        } else {
            isHeating = false;
            System.out.println("The microwave stopped");
        }
        return isHeating;
    }
}

