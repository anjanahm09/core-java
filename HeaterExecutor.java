class HeaterExecutor {
    public static void main(String[] heating) {

        boolean ref = Heater.onOrOff();
        System.out.println("Heater status : " + ref);

        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();   
		
        Heater.decreaseTemperature();
        Heater.decreaseTemperature();
        Heater.decreaseTemperature();
        Heater.decreaseTemperature();
        Heater.decreaseTemperature();
        Heater.decreaseTemperature();   
    }
}