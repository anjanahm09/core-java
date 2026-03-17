class Company{
       int companyId;
       String companyName;
       String companyLocation;
       Project project;
       
       public void getCompanyDetails(){
          System.out.println("The Company Id is "+ this.companyId);
          System.out.println("The Company name is "+this.companyName);
          System.out.println("The Company location is "+this.companyLocation);
          this.project.getProjectDetails();
          System.out.println("..............................");
       }
    }
