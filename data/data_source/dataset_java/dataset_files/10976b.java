public class GPTCloneBench  {

 public static void main (String [] args) throws ParseException  {
	
    String month = "08";
		
    String day = "05";
		
    String year = "2015";
		
    LocalDateTime localDateTime = LocalDateTime.of(Integer.parseInt(year), Integer.parseInt(month), Integer.parseInt(day), 0, 0);
		
    DayOfWeek dayOfWeek = DayOfWeek.from(localDateTime);
		
    System.out.println(dayOfWeek.getDisplayName(TextStyle.FULL, Locale.US).toUpperCase());
		

	}


}