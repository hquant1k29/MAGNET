public class GPTCloneBench  {

 public String getNextMonth (boolean maxDate)  {
	
    Calendar calendar = Calendar.getInstance ();
		
    calendar.set (year, monthNo + 1, 1);
		
    if (maxDate) 
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum (Calendar.DAY_OF_MONTH));
		
    else 
        calendar.set(Calendar.DAY_OF_MONTH, day);
		
    return (String.format("%d-%d-%d", calendar.get (Calendar.YEAR), calendar.get (Calendar.MONTH) + 1, calendar.get(Calendar.DAY_OF_MONTH)));
		

	}


}