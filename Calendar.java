class Calendar{
  int calendarId;
  String calendarCompany;
  Day day;
  
  public void getCalendarDetails(){
     System.out.println("The calendar id is "+ this.calendarId);
	 System.out.println("The calendar company is "+this.calendarCompany);
	 this.day.getDayDetails();
  }
}