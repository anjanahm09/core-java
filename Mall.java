class Mall{
       int mallId;
       String mallName;
       String mallLocation;
       Shop shop;
       
       public void getMallDetails(){
          System.out.println("The Mall Id is "+ this.mallId);
          System.out.println("The Mall name is "+this.mallName);
          System.out.println("The Mall location is "+this.mallLocation);
          this.shop.getShopDetails();
          System.out.println("..............................");
       }
    }