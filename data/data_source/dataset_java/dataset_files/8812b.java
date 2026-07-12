public class GPTCloneBench  {

 public static Calendar getLastFriday (Calendar cal, int offset)  {
	
    int dayofweek;
		
    cal.add (Calendar.MONTH, offset);
		
    cal.set (Calendar.DAY_OF_MONTH, cal.getActualMaximum (Calendar.DAY_OF_MONTH));
		
    dayofweek = cal.get (Calendar.DAY_OF_WEEK);
		
    while (dayofweek != Calendar.FRIDAY)  {
		
        cal.add(Calendar.DAY_OF_MONTH, -1);
			
        dayofweek = cal.get(Calendar.DAY_OF_WEEK);
			
    
		}
    return cal;
		

	}


}