class MicrowaveExecutor {
    public static void main(String[] heat) {

        boolean ref = Microwave.onOrOff();
        System.out.println("Microwave status : " + ref);

        Microwave.increaseTime();
        Microwave.increaseTime();
        Microwave.increaseTime();
        Microwave.increaseTime();
        Microwave.increaseTime();
        Microwave.increaseTime();   
		
        Microwave.decreaseTime();
        Microwave.decreaseTime();
        Microwave.decreaseTime();
        Microwave.decreaseTime();
        Microwave.decreaseTime();
        Microwave.decreaseTime();   
    }
}