public class GPTCloneBench  {

 public static void main (String [] args) throws ParseException  {
	
    String month = "08";
		
    String day = "05";
		
    String year = "2015";
		
    LocalDate inputDate = LocalDate.of(Integer.parseInt(year), Integer.parseInt(month),Integer.parseInt(day));
		
    DayOfWeek dayOfWeek = DayOfWeek.from(inputDate);
		
    String dayOfWeekStr = dayOfWeek.getDisplayName(TextStyle.FULL, Locale.US).toUpperCase();
		
    System.out.println(dayOfWeekStr);
		

	}


}