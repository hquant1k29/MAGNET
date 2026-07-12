public class GPTCloneBench  {

public static void main (String [] args) throws ParseException  {
	
    String dateStr = "05/08/2015";
		
    Date date = new SimpleDateFormat ("dd/MM/yyyy").parse (dateStr);
		
    System.out.println (new SimpleDateFormat("EEEE", Locale.US).format(date).toUpperCase());
		

	}


}