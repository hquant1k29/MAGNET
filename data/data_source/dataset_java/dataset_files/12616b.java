public class GPTCloneBench  {

public static void main(String[] args) throws ParseException  {
	
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		
    LocalDate parsedDate = LocalDate.parse("08/05/2015", formatter);
		
    DayOfWeek dow = parsedDate.getDayOfWeek();
		
    System.out.println(dow.getDisplayName(TextStyle.FULL, Locale.US).toUpperCase());
		

	}


}