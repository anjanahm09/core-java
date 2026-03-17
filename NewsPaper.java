class NewsPaper{
       int newspaperId;
       String newspaperName;
       String newspaperLocation;
       Article article;
       
       public void getNewsPaperDetails(){
          System.out.println("The NewsPaper Id is "+ this.newspaperId);
          System.out.println("The NewsPaper name is "+this.newspaperName);
          System.out.println("The NewsPaper location is "+this.newspaperLocation);
          this.article.getArticleDetails();
          System.out.println("..............................");
       }
    }