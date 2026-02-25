class Elevator {

    static String buildingName;
    static int elevatorNumber;
    static int capacity;          
    static int currentFloor;
    static int totalFloors;
    static boolean isWorking;
    static String type;           

    public static boolean createElevator(String bName, int eNo, int cap,
                                         int cFloor, int tFloors,
                                         boolean working, String typ) {

        boolean isElevatorCreated = false;

        boolean isBuildingValid = false;
        boolean isNumberValid = false;
        boolean isCapacityValid = false;
        boolean isCurrentFloorValid = false;
        boolean isTotalFloorsValid = false;
        boolean isTypeValid = false;

        if (bName != null && !bName.isEmpty()) {
            buildingName = bName;
            isBuildingValid = true;
        } else {
            System.out.println("Building name not valid");
        }

        if (eNo > 0) {
            elevatorNumber = eNo;
            isNumberValid = true;
        } else {
            System.out.println("Elevator number not valid");
        }

        if (cap > 0) {
            capacity = cap;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (cFloor >= 0) {
            currentFloor = cFloor;
            isCurrentFloorValid = true;
        } else {
            System.out.println("Current floor not valid");
        }

        if (tFloors > 0) {
            totalFloors = tFloors;
            isTotalFloorsValid = true;
        } else {
            System.out.println("Total floors not valid");
        }

        isWorking = working;

        if (typ != null && !typ.isEmpty()) {
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Elevator type not valid");
        }

        if (isBuildingValid && isNumberValid && isCapacityValid &&
            isCurrentFloorValid && isTotalFloorsValid && isTypeValid) {
            isElevatorCreated = true;
        }

        return isElevatorCreated;
    }

    public static void getElevatorDetails() {
        System.out.println("Fetching Elevator Details...........");
        System.out.println("Building Name : " + buildingName);
        System.out.println("Elevator Number : " + elevatorNumber);
        System.out.println("Capacity : " + capacity + " persons");
        System.out.println("Current Floor : " + currentFloor);
        System.out.println("Total Floors : " + totalFloors);
        System.out.println("Working Status : " + isWorking);
        System.out.println("Type : " + type);
    }
}