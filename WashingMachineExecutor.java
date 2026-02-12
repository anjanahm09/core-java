class WashingMachineExecutor {
    public static void main(String[] wash) {

        boolean ref = WashingMachine.onOrOff();
        System.out.println("Washing Machine status : " + ref);

        WashingMachine.increaseLevel();
        WashingMachine.increaseLevel();
        WashingMachine.increaseLevel();
        WashingMachine.increaseLevel();
        WashingMachine.increaseLevel();
        WashingMachine.increaseLevel();   
		
        WashingMachine.decreaseLevel();
        WashingMachine.decreaseLevel();
        WashingMachine.decreaseLevel();
        WashingMachine.decreaseLevel();
        WashingMachine.decreaseLevel();
        WashingMachine.decreaseLevel();   
    }
}
