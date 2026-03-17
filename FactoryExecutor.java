class FactoryExecutor{
   public static void main(String[] args){

      Factory factory1 = new Factory();
      factory1.factoryId = 1;
      factory1.factoryName = "Toyota Manufacturing";
      factory1.factoryLocation = "Japan";

      Machine machine1 = new Machine();
      machine1.machineName = "CNC Lathe";
      machine1.machineType = "Cutting";
      machine1.machineCategory = "Metal";
      machine1.machineDetail = "Precision Lathe Machine";
      machine1.machineValue = 500000;
      factory1.machine = machine1;

      Factory factory2 = new Factory();
      factory2.factoryId = 2;
      factory2.factoryName = "Tesla Gigafactory";
      factory2.factoryLocation = "Texas";

      Machine machine2 = new Machine();
      machine2.machineName = "Robotic Arm";
      machine2.machineType = "Automation";
      machine2.machineCategory = "Assembly";
      machine2.machineDetail = "Industrial Robot";
      machine2.machineValue = 750000;
      factory2.machine = machine2;

      Factory factory3 = new Factory();
      factory3.factoryId = 3;
      factory3.factoryName = "Samsung Electronics Plant";
      factory3.factoryLocation = "South Korea";

      Machine machine3 = new Machine();
      machine3.machineName = "SMT Machine";
      machine3.machineType = "Electronics";
      machine3.machineCategory = "PCB Assembly";
      machine3.machineDetail = "Surface Mount Technology";
      machine3.machineValue = 900000;
      factory3.machine = machine3;

      Factory factory4 = new Factory();
      factory4.factoryId = 4;
      factory4.factoryName = "Foxconn Manufacturing";
      factory4.factoryLocation = "China";

      Machine machine4 = new Machine();
      machine4.machineName = "Pick and Place Machine";
      machine4.machineType = "Automation";
      machine4.machineCategory = "Electronics";
      machine4.machineDetail = "Component Placement";
      machine4.machineValue = 800000;
      factory4.machine = machine4;

      Factory factory5 = new Factory();
      factory5.factoryId = 5;
      factory5.factoryName = "BMW Production Plant";
      factory5.factoryLocation = "Germany";

      Machine machine5 = new Machine();
      machine5.machineName = "Laser Cutting Machine";
      machine5.machineType = "Cutting";
      machine5.machineCategory = "Metal";
      machine5.machineDetail = "High Precision Laser";
      machine5.machineValue = 600000;
      factory5.machine = machine5;

      Factory factory6 = new Factory();
      factory6.factoryId = 6;
      factory6.factoryName = "Intel Chip Factory";
      factory6.factoryLocation = "USA";

      Machine machine6 = new Machine();
      machine6.machineName = "Lithography Machine";
      machine6.machineType = "Semiconductor";
      machine6.machineCategory = "Chip Production";
      machine6.machineDetail = "Advanced Lithography";
      machine6.machineValue = 1000000;
      factory6.machine = machine6;

      Factory factory7 = new Factory();
      factory7.factoryId = 7;
      factory7.factoryName = "Tata Steel Plant";
      factory7.factoryLocation = "India";

      Machine machine7 = new Machine();
      machine7.machineName = "Rolling Mill";
      machine7.machineType = "Metal Processing";
      machine7.machineCategory = "Steel";
      machine7.machineDetail = "Steel Rolling Machine";
      machine7.machineValue = 650000;
      factory7.machine = machine7;

      Factory factory8 = new Factory();
      factory8.factoryId = 8;
      factory8.factoryName = "Hyundai Manufacturing";
      factory8.factoryLocation = "South Korea";

      Machine machine8 = new Machine();
      machine8.machineName = "Hydraulic Press";
      machine8.machineType = "Pressing";
      machine8.machineCategory = "Metal";
      machine8.machineDetail = "Heavy Duty Press";
      machine8.machineValue = 550000;
      factory8.machine = machine8;

      Factory factory9 = new Factory();
      factory9.factoryId = 9;
      factory9.factoryName = "Coca Cola Bottling Plant";
      factory9.factoryLocation = "USA";

      Machine machine9 = new Machine();
      machine9.machineName = "Bottle Filling Machine";
      machine9.machineType = "Packaging";
      machine9.machineCategory = "Food Industry";
      machine9.machineDetail = "Automatic Filling";
      machine9.machineValue = 300000;
      factory9.machine = machine9;

      Factory factory10 = new Factory();
      factory10.factoryId = 10;
      factory10.factoryName = "Nestle Food Factory";
      factory10.factoryLocation = "Switzerland";

      Machine machine10 = new Machine();
      machine10.machineName = "Food Mixer";
      machine10.machineType = "Processing";
      machine10.machineCategory = "Food";
      machine10.machineDetail = "Industrial Mixer";
      machine10.machineValue = 200000;
      factory10.machine = machine10;

      Factory factory11 = new Factory();
      factory11.factoryId = 11;
      factory11.factoryName = "Adidas Shoe Factory";
      factory11.factoryLocation = "Vietnam";

      Machine machine11 = new Machine();
      machine11.machineName = "Sewing Machine";
      machine11.machineType = "Textile";
      machine11.machineCategory = "Footwear";
      machine11.machineDetail = "Industrial Stitching";
      machine11.machineValue = 100000;
      factory11.machine = machine11;

      Factory factory12 = new Factory();
      factory12.factoryId = 12;
      factory12.factoryName = "Nike Manufacturing";
      factory12.factoryLocation = "Indonesia";

      Machine machine12 = new Machine();
      machine12.machineName = "Injection Molding Machine";
      machine12.machineType = "Molding";
      machine12.machineCategory = "Plastic";
      machine12.machineDetail = "Plastic Shoe Sole Production";
      machine12.machineValue = 450000;
      factory12.machine = machine12;

      Factory factory13 = new Factory();
      factory13.factoryId = 13;
      factory13.factoryName = "LG Electronics Plant";
      factory13.factoryLocation = "South Korea";

      Machine machine13 = new Machine();
      machine13.machineName = "PCB Drilling Machine";
      machine13.machineType = "Electronics";
      machine13.machineCategory = "Circuit Boards";
      machine13.machineDetail = "Precision PCB Drill";
      machine13.machineValue = 350000;
      factory13.machine = machine13;

      Factory factory14 = new Factory();
      factory14.factoryId = 14;
      factory14.factoryName = "Bosch Manufacturing";
      factory14.factoryLocation = "Germany";

      Machine machine14 = new Machine();
      machine14.machineName = "Grinding Machine";
      machine14.machineType = "Finishing";
      machine14.machineCategory = "Metal";
      machine14.machineDetail = "Surface Grinder";
      machine14.machineValue = 220000;
      factory14.machine = machine14;

      Factory factory15 = new Factory();
      factory15.factoryId = 15;
      factory15.factoryName = "Siemens Industry";
      factory15.factoryLocation = "Germany";

      Machine machine15 = new Machine();
      machine15.machineName = "Turbine Assembly Machine";
      machine15.machineType = "Energy";
      machine15.machineCategory = "Power";
      machine15.machineDetail = "Industrial Turbine Builder";
      machine15.machineValue = 1200000;
      factory15.machine = machine15;

      Factory factory16 = new Factory();
      factory16.factoryId = 16;
      factory16.factoryName = "Sony Electronics Factory";
      factory16.factoryLocation = "Japan";

      Machine machine16 = new Machine();
      machine16.machineName = "Camera Assembly Machine";
      machine16.machineType = "Electronics";
      machine16.machineCategory = "Camera";
      machine16.machineDetail = "Precision Assembly";
      machine16.machineValue = 340000;
      factory16.machine = machine16;

      Factory factory17 = new Factory();
      factory17.factoryId = 17;
      factory17.factoryName = "Dell Computer Factory";
      factory17.factoryLocation = "USA";

      Machine machine17 = new Machine();
      machine17.machineName = "Motherboard Assembly Machine";
      machine17.machineType = "Electronics";
      machine17.machineCategory = "Computer";
      machine17.machineDetail = "Motherboard Production";
      machine17.machineValue = 420000;
      factory17.machine = machine17;

      Factory factory18 = new Factory();
      factory18.factoryId = 18;
      factory18.factoryName = "Apple Manufacturing";
      factory18.factoryLocation = "China";

      Machine machine18 = new Machine();
      machine18.machineName = "iPhone Assembly Robot";
      machine18.machineType = "Automation";
      machine18.machineCategory = "Mobile";
      machine18.machineDetail = "Smartphone Assembly";
      machine18.machineValue = 950000;
      factory18.machine = machine18;

      Factory factory19 = new Factory();
      factory19.factoryId = 19;
      factory19.factoryName = "Pepsi Bottling Plant";
      factory19.factoryLocation = "USA";

      Machine machine19 = new Machine();
      machine19.machineName = "Bottle Labeling Machine";
      machine19.machineType = "Packaging";
      machine19.machineCategory = "Beverage";
      machine19.machineDetail = "Automatic Labeling";
      machine19.machineValue = 180000;
      factory19.machine = machine19;

      Factory factory20 = new Factory();
      factory20.factoryId = 20;
      factory20.factoryName = "Mahindra Tractor Plant";
      factory20.factoryLocation = "India";

      Machine machine20 = new Machine();
      machine20.machineName = "Engine Assembly Machine";
      machine20.machineType = "Automobile";
      machine20.machineCategory = "Engine";
      machine20.machineDetail = "Tractor Engine Assembly";
      machine20.machineValue = 700000;
      factory20.machine = machine20;

      factory1.getFactoryDetails();
      factory2.getFactoryDetails();
      factory3.getFactoryDetails();
      factory4.getFactoryDetails();
      factory5.getFactoryDetails();
      factory6.getFactoryDetails();
      factory7.getFactoryDetails();
      factory8.getFactoryDetails();
      factory9.getFactoryDetails();
      factory10.getFactoryDetails();
      factory11.getFactoryDetails();
      factory12.getFactoryDetails();
      factory13.getFactoryDetails();
      factory14.getFactoryDetails();
      factory15.getFactoryDetails();
      factory16.getFactoryDetails();
      factory17.getFactoryDetails();
      factory18.getFactoryDetails();
      factory19.getFactoryDetails();
      factory20.getFactoryDetails();
   }
}