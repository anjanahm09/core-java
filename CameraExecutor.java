class CameraExecutor {
    public static void main(String[] cam) {

        boolean createCamera = Camera.createCamera("Canon","EOS1500D",45000,24,"Zoom",
                true,true,1200,"Black",64);

        if (createCamera) {
            System.out.println("Camera created successfully");
        } else {
            System.out.println("Camera creation failed");
        }

        Camera.getCameraDetails();
    }
}