public class GPTCloneBench  {

public static void main (String [] args) throws ParseException  {
	
    String date = "08/05/2015";
		
    SimpleDateFormat dateFormat = new SimpleDateFormat ("dd/MM/yyyy");
		
    Date inputDate = dateFormat.parse (date);
		
    Calendar calendar = Calendar.getInstance ();
		
    calendar.setTime (inputDate);
		
    String dayOfWeek = calendar.getDisplayName (Calendar.DAY_OF_WEEK, Calendar.LONG, Locale.US).toUpperCase ();
		
    System.out.println (dayOfWeek);
		

	}


}