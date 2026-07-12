public class GPTCloneBench  {

 
public static Calendar getLastFriday(int offset, Calendar cal)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
		
    cal.add(Calendar.DAY_OF_MONTH, Calendar.FRIDAY - dayOfWeek + (dayOfWeek > Calendar.FRIDAY ? 0 : -7));
		
    return cal;
		

	}


}