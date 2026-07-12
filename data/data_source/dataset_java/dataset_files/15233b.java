public class GPTCloneBench  {

public static void main(String[] args) throws ParseException  {
	
    DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		
    Date date = df.parse("05/08/2015");
		
    String day = new SimpleDateFormat("EEEE", Locale.US).format(date);
		
    System.out.println(day.toUpperCase());
		

	}


}