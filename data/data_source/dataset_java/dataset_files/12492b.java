public class GPTCloneBench  {

 
public static Calendar getLastFriday(Calendar cal, int offset)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    while (cal.get(Calendar.DAY_OF_WEEK) != Calendar.FRIDAY)  {
		
        cal.add(Calendar.DAY_OF_MONTH, -1);
			
    
		}
    return cal;
		

	}


}