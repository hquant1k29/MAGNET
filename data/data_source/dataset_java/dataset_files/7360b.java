public class GPTCloneBench  {

 public static void main (String [] args) throws Exception  {
	
    String month = "08";
		
    String day = "05";
		
    String year = "2015";
		
    String inputDateStr = day + "/" + month + "/" + year;
		
    SimpleDateFormat sdf = new SimpleDateFormat ("dd/MM/yyyy");
		
    Date inputDate = sdf.parse(inputDateStr);
		
    Calendar cal = GregorianCalendar.getInstance();
		
    cal.setTime(inputDate);
		
    String dayOfWeek = cal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.LONG, Locale.US).toUpperCase();
		
    System.out.println(dayOfWeek);
		

	}


}