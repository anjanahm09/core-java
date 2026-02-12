class RefrigeratorExecutor {
    public static void main(String[] refrigerators) {

        boolean ref = Refrigerator.onOrOff();
        System.out.println("Refrigerator status : " + ref);

        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();   
		
        Refrigerator.decreaseTemperature();
        Refrigerator.decreaseTemperature();
        Refrigerator.decreaseTemperature();
        Refrigerator.decreaseTemperature();
        Refrigerator.decreaseTemperature();
        Refrigerator.decreaseTemperature();   
    }
}
