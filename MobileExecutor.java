class MobileExecutor {
    public static void main(String[] phone) {

        boolean ref = Mobile.onOrOff();
        System.out.println("Mobile status : " + ref);

        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();   
		
        Mobile.decreaseVolume();
        Mobile.decreaseVolume();
        Mobile.decreaseVolume();
        Mobile.decreaseVolume();
        Mobile.decreaseVolume();
        Mobile.decreaseVolume();   
    }
}
