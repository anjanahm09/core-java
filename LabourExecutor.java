class LabourExecutor {

    public static void main(String[] args) {

        Labour labourOne = new Labour();

        labourOne.name = "Ramesh";
        labourOne.age = 35;
        labourOne.dailyWage = 600;
        labourOne.workType = "Construction";
        labourOne.available = true;

        String[] skillsOne = {"Brick Laying", "Cement Mixing", "Plastering"};
        labourOne.skills = skillsOne;

        String[] toolsOne = {"Shovel", "Trowel", "Hammer"};
        labourOne.tools = toolsOne;

        String[] locationsOne = {"Bangalore", "Mysore", "Tumkur"};
        labourOne.workLocations = locationsOne;


        Labour labourTwo = new Labour();

        labourTwo.name = "Suresh";
        labourTwo.age = 30;
        labourTwo.dailyWage = 550;
        labourTwo.workType = "Painting";
        labourTwo.available = true;

        String[] skillsTwo = {"Wall Painting", "Polishing", "Color Mixing"};
        labourTwo.skills = skillsTwo;

        String[] toolsTwo = {"Paint Brush", "Roller", "Ladder"};
        labourTwo.tools = toolsTwo;

        String[] locationsTwo = {"Bangalore", "Mandya", "Ramanagara"};
        labourTwo.workLocations = locationsTwo;


        Labour labourThree = new Labour();

        labourThree.name = "Mahesh";
        labourThree.age = 40;
        labourThree.dailyWage = 650;
        labourThree.workType = "Carpentry";
        labourThree.available = true;

        String[] skillsThree = {"Wood Cutting", "Furniture Making", "Polishing"};
        labourThree.skills = skillsThree;

        String[] toolsThree = {"Saw", "Hammer", "Drill Machine"};
        labourThree.tools = toolsThree;

        String[] locationsThree = {"Bangalore", "Kolar", "Chikkaballapur"};
        labourThree.workLocations = locationsThree;


        Labour labourFour = new Labour();

        labourFour.name = "Ravi";
        labourFour.age = 28;
        labourFour.dailyWage = 500;
        labourFour.workType = "Electric Work";
        labourFour.available = true;

        String[] skillsFour = {"Wiring", "Switch Installation", "Repair"};
        labourFour.skills = skillsFour;

        String[] toolsFour = {"Tester", "Pliers", "Screwdriver"};
        labourFour.tools = toolsFour;

        String[] locationsFour = {"Bangalore", "Hosur", "Krishnagiri"};
        labourFour.workLocations = locationsFour;



        System.out.println("The name of the labour is " + labourOne.name);
        System.out.println("The age of the labour is " + labourOne.age);
        System.out.println("The daily wage is " + labourOne.dailyWage);

        for(String skill : labourOne.skills){
            System.out.println(skill);
        }

        for(String tool : labourOne.tools){
            System.out.println(tool);
        }

        for(String location : labourOne.workLocations){
            System.out.println(location);
        }


        System.out.println("The name of the labour is " + labourTwo.name);
        System.out.println("The age of the labour is " + labourTwo.age);
        System.out.println("The daily wage is " + labourTwo.dailyWage);

        for(String skill : labourTwo.skills){
            System.out.println(skill);
        }

        for(String tool : labourTwo.tools){
            System.out.println(tool);
        }

        for(String location : labourTwo.workLocations){
            System.out.println(location);
        }


        System.out.println("The name of the labour is " + labourThree.name);
        System.out.println("The age of the labour is " + labourThree.age);
        System.out.println("The daily wage is " + labourThree.dailyWage);

        for(String skill : labourThree.skills){
            System.out.println(skill);
        }

        for(String tool : labourThree.tools){
            System.out.println(tool);
        }

        for(String location : labourThree.workLocations){
            System.out.println(location);
        }


        System.out.println("The name of the labour is " + labourFour.name);
        System.out.println("The age of the labour is " + labourFour.age);
        System.out.println("The daily wage is " + labourFour.dailyWage);

        for(String skill : labourFour.skills){
            System.out.println(skill);
        }

        for(String tool : labourFour.tools){
            System.out.println(tool);
        }

        for(String location : labourFour.workLocations){
            System.out.println(location);
        }

    }
}