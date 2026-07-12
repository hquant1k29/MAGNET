public class GPTCloneBench  {

public static void main(String[] args) throws ParseException  {
	
    SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
		
    String dateInString = "08/05/2015";
		
    Date date = formatter.parse(dateInString);
		
    SimpleDateFormat sdf = new SimpleDateFormat("EEEE", Locale.US);
		
    System.out.println(sdf.format(date).toUpperCase());
		

	}


}