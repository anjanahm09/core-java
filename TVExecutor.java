class TVExecutor {
    public static void main(String[] television) {

        boolean ref = TV.onOrOff();
        System.out.println("TV status : " + ref);

        TV.increaseVolume();
        TV.increaseVolume();
        TV.increaseVolume();
        TV.increaseVolume();
        TV.increaseVolume();
        TV.increaseVolume();   
		
        TV.decreaseVolume();
        TV.decreaseVolume();
        TV.decreaseVolume();
        TV.decreaseVolume();
        TV.decreaseVolume();
        TV.decreaseVolume();   
    }
}
