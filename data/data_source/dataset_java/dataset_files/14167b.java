public class GPTCloneBench  {

public static void main (String [] args) throws ParseException  {
	
    SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy");
		
    String strDate = "08/05/2015";
		
    Date date = format.parse(strDate);
		
    format.applyPattern("EEEE");
		
    String finalDay = format.format(date);
		
    System.out.println(finalDay.toUpperCase());
		

	}


}