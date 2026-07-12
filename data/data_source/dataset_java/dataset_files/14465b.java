public class GPTCloneBench  {

 
public static Calendar getLastFriday (int offset, Calendar cal)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    cal.set(Calendar.DAY_OF_WEEK, Calendar.FRIDAY);
		
    return cal;
		

	}


}