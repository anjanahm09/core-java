class LinkedIn{
       int linkedinId;
       String linkedinName;
       String linkedinLocation;
       Profile profile;
       
       public void getLinkedInDetails(){
          System.out.println("The LinkedIn Id is "+ this.linkedinId);
          System.out.println("The LinkedIn name is "+this.linkedinName);
          System.out.println("The LinkedIn location is "+this.linkedinLocation);
          this.profile.getProfileDetails();
          System.out.println("..............................");
       }
    }