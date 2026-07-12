public class GPTCloneBench  {

 
public static Calendar getLastFriday (int offset, Calendar cal)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    cal.roll(Calendar.DAY_OF_WEEK, (cal.getTimeZone().getOffset(cal.getTimeInMillis()) > 0 ? -1 : 1) * (Calendar.FRIDAY - cal.get(Calendar.DAY_OF_WEEK)));
		
    return cal;
		

	}


}