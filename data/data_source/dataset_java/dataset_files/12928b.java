public class GPTCloneBench  {

public static void main(String[] args) throws ParseException  {
	
    String input = "05/08/2015";
		
    DateFormat format = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
		
    Date date = format.parse(input);
		
    Calendar calendar = Calendar.getInstance();
		
    calendar.setTime(date);
		
    System.out.println(calendar.get(Calendar.DAY_OF_WEEK));
		

	}


}