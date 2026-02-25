class PlayStoreExecutor {
    public static void main(String[] args) {

        boolean appCreated = PlayStore.createApp("WhatsApp","Meta",75,4.3,
                500000000,"Communication",true,"2.24.1","Android 8+");

        if (appCreated) {
            System.out.println("App created successfully");
        } else {
            System.out.println("App creation failed");
        }

        PlayStore.getAppDetails();
    }
}