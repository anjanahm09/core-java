class AC {
    static boolean isCooling;

    static boolean onOrOff() {
        if (isCooling == false) {
            isCooling = true;
            System.out.println("The AC is cooling");
        } else {
            isCooling = false;
            System.out.println("The AC is stopped");
        }
        return isCooling;
    }
}
