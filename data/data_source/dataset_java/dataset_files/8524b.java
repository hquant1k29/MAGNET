public class GPTCloneBench  {

 public static boolean isBetween (int currentMonth, int currentDay, int fromMonth, int fromDay, int untilMonth, int untilDay)  {
	
    MonthDay present = MonthDay.of (currentMonth, currentDay);
		
    MonthDay since = MonthDay.of (fromMonth, fromDay);
		
    MonthDay upTo = MonthDay.of (untilMonth, untilDay);
		
    if (since.isBefore(upTo))  {
		
        return present.isAfter(since) && present.isBefore(upTo);
			
    
		} else  {
		
        return present.isBefore(upTo) || present.isAfter(since);
			
    
		}

	}


}