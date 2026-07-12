public class GPTCloneBench  {

public static Calendar getFirstThursday (Calendar cal, int offset)  {
	
    int dayofweek;
		
    cal.set (Calendar.MONTH, cal.get (Calendar.MONTH) + offset);
		
    cal.set (Calendar.DAY_OF_MONTH, cal.getActualMinimum (Calendar.DAY_OF_MONTH));
		
    dayofweek = cal.get (Calendar.DAY_OF_WEEK);
		
    if (dayofweek > Calendar.THURSDAY) cal.set (Calendar.DAY_OF_MONTH, cal.get (Calendar.DAY_OF_MONTH) + 7 + Calendar.THURSDAY - dayofweek);
		
    else cal.set (Calendar.DAY_OF_MONTH, cal.get (Calendar.DAY_OF_MONTH) - dayofweek + Calendar.THURSDAY);
		
    return cal;
		

	}


}