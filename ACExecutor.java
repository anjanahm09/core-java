class ACExecutor {
    public static void main(String[] airconditioner) {

        boolean ref = AC.onOrOff();
        System.out.println("AC status : " + ref);

        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();   
		
        AC.decreaseTemperature();
        AC.decreaseTemperature();
        AC.decreaseTemperature();
        AC.decreaseTemperature();
        AC.decreaseTemperature();
        AC.decreaseTemperature();   
    }
}
