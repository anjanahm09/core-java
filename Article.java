class Article{
       String articleName;
       String articleType;
       String articleCategory;
       String articleDetail;
       int articleValue;
       
       public void getArticleDetails(){
          System.out.println("The Article name is "+this.articleName);
          System.out.println("The Article type is "+this.articleType);
          System.out.println("The Article category is "+this.articleCategory);
          System.out.println("The Article detail is "+this.articleDetail);
          System.out.println("The Article value is "+this.articleValue);
       }
    }