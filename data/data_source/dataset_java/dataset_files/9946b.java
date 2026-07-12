public class GPTCloneBench  {

 public String getNextMonth (boolean maxDate)  {
	
    DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		
    Calendar calendar = Calendar.getInstance ();
		
    calendar.set (year, monthNo, day);
		
    calendar.add (Calendar.MONTH, 1);
		
    if (maxDate) 
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum (Calendar.DAY_OF_MONTH));
		
    else 
        calendar.set(Calendar.DAY_OF_MONTH, day);
		
    Date date = calendar.getTime ();
		
    return df.format(date);
		

	}


}