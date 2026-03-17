class Dance{
       int danceId;
       String danceName;
       String danceLocation;
       Form form;
       
       public void getDanceDetails(){
          System.out.println("The Dance Id is "+ this.danceId);
          System.out.println("The Dance name is "+this.danceName);
          System.out.println("The Dance location is "+this.danceLocation);
          this.form.getFormDetails();
          System.out.println("..............................");
       }
    }
