public class GPTCloneBench  {

public static Calendar getLastFriday(int offset, Calendar cal)  {
	
    cal.add(Calendar.MONTH, offset);
		
    cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		
    int diff = Calendar.FRIDAY - cal.get(Calendar.DAY_OF_WEEK);
		
    if(diff > 0) cal.add(Calendar.DAY_OF_MONTH, -7 + diff);
		
    else cal.add(Calendar.DAY_OF_MONTH, diff);
		
    return cal;
		

	}


}