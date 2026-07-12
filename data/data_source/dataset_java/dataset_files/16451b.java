public class GPTCloneBench  {

public static Calendar getLastFriday(int offset, Calendar cal)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, 1);
		
    cal.roll(Calendar.DAY_OF_MONTH, -1);
		
    while(cal.get(Calendar.DAY_OF_WEEK) != Calendar.FRIDAY) {
		
        cal.roll(Calendar.DAY_OF_MONTH, false);
			
    
		}
    return cal;
		

	}


}