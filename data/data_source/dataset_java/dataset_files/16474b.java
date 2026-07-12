public class GPTCloneBench  {

public static void main(String[] args) throws ParseException  {
	
    Date date = new SimpleDateFormat("dd/MM/yyyy").parse("05/08/2015");
		
    String dayOfWeek = DateFormat.getDateInstance(DateFormat.FULL, Locale.US).format(date).split(",")[0];
		
    System.out.println(dayOfWeek.toUpperCase());
		

	}


}