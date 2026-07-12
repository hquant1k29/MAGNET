public class GPTCloneBench  {

public static Calendar getLastFriday(int offset, Calendar cal)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    cal.set(Calendar.DAY_OF_WEEK, Calendar.FRIDAY);
		
    if(cal.get(Calendar.MONTH) == cal.getActualMaximum(Calendar.MONTH)) cal.roll(Calendar.DAY_OF_MONTH, -1);
		
    return cal;
		

	}


}