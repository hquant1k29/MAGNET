public class GPTCloneBench  {

 public static boolean isBetween (int currentMonth, int currentDay, int fromMonth, int fromDay, int untilMonth, int untilDay)  {
	
    MonthDay now = MonthDay.of (currentMonth, currentDay);
		
    MonthDay start = MonthDay.of (fromMonth, fromDay);
		
    MonthDay end = MonthDay.of (untilMonth, untilDay);
		
    MonthDay temp;
		 
       
    if (start.compareTo (end) > 0)  {
		  
        temp = start;
			  
        start = end;
			  
        end = temp;
			  
    
		}
      
    return now.compareTo (start) >= 0 && now.compareTo (end) <= 0;
		 

	} 


}