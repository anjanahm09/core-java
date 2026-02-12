class CameraExecutor {
    public static void main(String[] cameras) {

        boolean ref = Camera.onOrOff();
        System.out.println("Camera status : " + ref);

        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();  
		
        Camera.decreaseZoom();
        Camera.decreaseZoom();
        Camera.decreaseZoom();
        Camera.decreaseZoom();
        Camera.decreaseZoom();
        Camera.decreaseZoom();   
    }
}
