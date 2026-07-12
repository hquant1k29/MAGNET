public class GPTCloneBench  {

public static boolean isBetween (int dayOfMonth1, int monthOfYear1, int dayOfMonth2, int monthOfYear2, int dayOfMonth3, int monthOfYear3)  {
	
    MonthDay current = MonthDay.of (dayOfMonth1, monthOfYear1);
		
    MonthDay from = MonthDay.of (dayOfMonth2, monthOfYear2);
		
    MonthDay until = MonthDay.of (dayOfMonth3, monthOfYear3);
		
    if (from.isBefore(until))  {
		
        return current.isAfter(from) && current.isBefore(until);
			
    
		} else  {
		
        return current.isAfter(from) || current.isBefore(until);
			
    
		}

	}


}