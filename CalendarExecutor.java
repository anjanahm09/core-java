class CalendarExecutor{
  public static void main(String[] days){
    Calendar calendar = new Calendar();
	calendar.calendarId = 1;
	calendar.calendarCompany = "Microsoft";

    Day day = new Day();
    day.dayId = 1;
    calendar.day = day;

    calendar.getCalendarDetails();	
  }
}