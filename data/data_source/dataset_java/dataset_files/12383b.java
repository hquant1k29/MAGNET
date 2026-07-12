public class GPTCloneBench  {

public static void main(String[] args) throws ParseException  {
	
    DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
		
    Date date = formatter.parse("05/08/2015");
		
    Calendar cal = Calendar.getInstance();
		
    cal.setTime(date);
		
    System.out.println(cal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.LONG, Locale.US).toUpperCase());
		

	}


}