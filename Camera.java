class Camera {
    static boolean isRecording;

    static boolean onOrOff() {
        if (isRecording == false) {
            isRecording = true;
            System.out.println("The camera started recording");
        } else {
            isRecording = false;
            System.out.println("The camera stopped recording");
        }
        return isRecording;
    }
}
