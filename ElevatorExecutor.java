class ElevatorExecutor {
    public static void main(String[] args) {

        boolean created = Elevator.createElevator("Orion Mall",2,10,3,12,true,"Passenger");

        if (created) {
            System.out.println("Elevator created successfully");
        } else {
            System.out.println("Elevator creation failed");
        }

        Elevator.getElevatorDetails();
    }
}