class MovieExecutor {
    public static void main(String[] args) {

        boolean movieCreated = Movie.createMovie("Kantara","Kannada","Rishab Shetty",
                "Rishab Shetty",9.2,148,true);

        if (movieCreated) {
            System.out.println("Movie created successfully");
        } else {
            System.out.println("Movie creation failed");
        }

        Movie.getMovieDetails();
    }
}