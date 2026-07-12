public class GPTCloneBench  {

public static void main (String [] args) throws ParseException  {
	
    String date = "05/08/2015";
		
    Date d = new SimpleDateFormat("dd/MM/yyyy").parse(date);
		
    DateFormat f = new SimpleDateFormat("EEEE");
		
    System.out.println(f.format(d).toUpperCase());
		

	}


}