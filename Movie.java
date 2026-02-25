class Movie {

    static String movieName;
    static String language;
    static String hero;
    static String director;
    static double rating;
    static int duration;
    static boolean isReleased;

    public static boolean createMovie(String name, String lang, String leadActor,
                                      String dir, double rate, int dur, boolean released) {

        boolean isMovieCreated = false;

        boolean isNameValid = false;
        boolean isLangValid = false;
        boolean isHeroValid = false;
        boolean isDirectorValid = false;
        boolean isRatingValid = false;
        boolean isDurationValid = false;

        if (name != null && !name.isEmpty()) {
            movieName = name;
            isNameValid = true;
        } else {
            System.out.println("Movie name not valid");
        }

        if (lang != null && !lang.isEmpty()) {
            language = lang;
            isLangValid = true;
        } else {
            System.out.println("Language not valid");
        }

        if (leadActor != null && !leadActor.isEmpty()) {
            hero = leadActor;
            isHeroValid = true;
        } else {
            System.out.println("Hero name not valid");
        }

        if (dir != null && !dir.isEmpty()) {
            director = dir;
            isDirectorValid = true;
        } else {
            System.out.println("Director name not valid");
        }

        if (rate >= 0 && rate <= 10) {
            rating = rate;
            isRatingValid = true;
        } else {
            System.out.println("Rating not valid");
        }

        if (dur > 0) {
            duration = dur;
            isDurationValid = true;
        } else {
            System.out.println("Duration not valid");
        }

        isReleased = released;

        if (isNameValid && isLangValid && isHeroValid &&
            isDirectorValid && isRatingValid && isDurationValid) {
            isMovieCreated = true;
        }

        return isMovieCreated;
    }

    public static void getMovieDetails() {
        System.out.println("Fetching Movie Details...........");
        System.out.println("Movie Name : " + movieName);
        System.out.println("Language : " + language);
        System.out.println("Hero : " + hero);
        System.out.println("Director : " + director);
        System.out.println("Rating : " + rating);
        System.out.println("Duration (minutes) : " + duration);
        System.out.println("Released : " + isReleased);
    }
}