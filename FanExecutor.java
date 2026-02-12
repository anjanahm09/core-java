class FanExecutor {
    public static void main(String[] fans) {

        boolean ref = Fan.onOrOff();
        System.out.println("Fan status : " + ref);

        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();   
		
        Fan.decreaseSpeed();
        Fan.decreaseSpeed();
        Fan.decreaseSpeed();
        Fan.decreaseSpeed();
        Fan.decreaseSpeed();
        Fan.decreaseSpeed();  
    }
}