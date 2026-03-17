class ProgrammingLanguage{
       int programminglanguageId;
       String programminglanguageName;
       String programminglanguageLocation;
       Syntax syntax;
       
       public void getProgrammingLanguageDetails(){
          System.out.println("The ProgrammingLanguage Id is "+ this.programminglanguageId);
          System.out.println("The ProgrammingLanguage name is "+this.programminglanguageName);
          System.out.println("The ProgrammingLanguage location is "+this.programminglanguageLocation);
          this.syntax.getSyntaxDetails();
          System.out.println("..............................");
       }
    }
