public class GPTCloneBench  {

public String getNextMonthType4 (boolean maxDate)  {
	
    Calendar calendar = Calendar.getInstance ();
		
    calendar.set (year, monthNo, 1);
		
    calendar.add (Calendar.MONTH, 1);
		
    int maxD = 0;
		
    if (maxDate)  {
		
        maxD = calendar.getActualMaximum (Calendar.DAY_OF_MONTH);
			
    
		}
    calendar.set (Calendar.DAY_OF_MONTH, maxD == 0 ? day : maxD);
		
    String date = (calendar.get (Calendar.YEAR)) + "-" + (calendar.get (Calendar.MONTH) + 1) + "-" + calendar.get (Calendar.DAY_OF_MONTH);
		
    calendar.clear ();
		
    return date;
		

	}


}