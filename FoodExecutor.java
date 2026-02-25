class FoodExecutor {
    public static void main(String[] args) {

        boolean created = Food.createFood("Masala Dosa","South Indian",80,true,350);

        if (created) {
            System.out.println("Food created successfully");
        } else {
            System.out.println("Food creation failed");
        }

        Food.getFoodDetails();
    }
}