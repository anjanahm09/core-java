class Camera {

    static boolean isRecording = false;
    static int currentZoom ;
    static int minZoom ;
    static int maxZoom = 5;

    static boolean onOrOff() {

        if (!isRecording) {
            isRecording = true;
            System.out.println("The camera is turned ON");
        } else {
            isRecording = false;
            System.out.println("The camera is turned OFF");
        }

        return isRecording;
    }

    public static void increaseZoom() {

        if (isRecording) {

            if (currentZoom < maxZoom) {
                currentZoom++;
                System.out.println("Current Zoom Level : " + currentZoom + "x");
            } else {
                System.out.println("Maximum zoom level reached...");
            }

        } else {
            System.out.println("Please turn ON the camera first!");
        }
    }

    public static void decreaseZoom() {

        if (isRecording) {

            if (currentZoom > minZoom) {
                currentZoom--;
                System.out.println("Current Zoom Level : " + currentZoom + "x");
            } else {
                System.out.println("Zoom level is already at minimum...");
            }

        } else {
            System.out.println("Please turn ON the camera first!");
        }
    }
}