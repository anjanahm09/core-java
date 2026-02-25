class PlayStore {

    static String appName;
    static String developer;
    static double appSize;
    static double rating;
    static int downloads;
    static String category;
    static boolean isFree;
    static String version;
    static String requiredOS;

    public static boolean createApp(String name, String dev, double size, double rate,
                                    int down, String cat, boolean free,
                                    String ver, String os) {

        boolean isAppCreated = false;

        boolean isNameValid = false;
        boolean isDevValid = false;
        boolean isSizeValid = false;
        boolean isRateValid = false;
        boolean isDownValid = false;
        boolean isCatValid = false;
        boolean isVerValid = false;
        boolean isOSValid = false;

        if (name != null && !name.isEmpty()) {
            appName = name;
            isNameValid = true;
        } else {
            System.out.println("App name not valid");
        }

        if (dev != null && !dev.isEmpty()) {
            developer = dev;
            isDevValid = true;
        } else {
            System.out.println("Developer not valid");
        }

        if (size > 0) {
            appSize = size;
            isSizeValid = true;
        } else {
            System.out.println("App size not valid");
        }

        if (rate >= 0 && rate <= 5) {
            rating = rate;
            isRateValid = true;
        } else {
            System.out.println("Rating not valid");
        }

        if (down > 0) {
            downloads = down;
            isDownValid = true;
        } else {
            System.out.println("Downloads not valid");
        }

        if (cat != null && !cat.isEmpty()) {
            category = cat;
            isCatValid = true;
        } else {
            System.out.println("Category not valid");
        }

        isFree = free;

        if (ver != null && !ver.isEmpty()) {
            version = ver;
            isVerValid = true;
        } else {
            System.out.println("Version not valid");
        }

        if (os != null && !os.isEmpty()) {
            requiredOS = os;
            isOSValid = true;
        } else {
            System.out.println("Required OS not valid");
        }

        if (isNameValid && isDevValid && isSizeValid && isRateValid &&
            isDownValid && isCatValid && isVerValid && isOSValid) {
            isAppCreated = true;
        }

        return isAppCreated;
    }

    public static void getAppDetails() {
        System.out.println("Fetching App Details...........");
        System.out.println("App Name : " + appName);
        System.out.println("Developer : " + developer);
        System.out.println("App Size : " + appSize);
        System.out.println("Rating : " + rating);
        System.out.println("Downloads : " + downloads);
        System.out.println("Category : " + category);
        System.out.println("Is Free : " + isFree);
        System.out.println("Version : " + version);
        System.out.println("Required OS : " + requiredOS);
    }
}