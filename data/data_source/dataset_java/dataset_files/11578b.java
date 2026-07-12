public class GPTCloneBench  {

 
public static Calendar getLastFriday(Calendar cal, int offset)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    cal.roll(Calendar.DAY_OF_WEEK, Calendar.FRIDAY - cal.get(Calendar.DAY_OF_WEEK));
		
    return cal;
		

	}


}