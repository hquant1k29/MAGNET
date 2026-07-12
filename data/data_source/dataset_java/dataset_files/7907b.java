public class GPTCloneBench  {

public static boolean isBetween (int month1, int day1, int month2, int day2, int month3, int day3)  {
	
    MonthDay a = MonthDay.of (month1, day1);
		
    MonthDay b = MonthDay.of (month2, day2);
		
    MonthDay c = MonthDay.of (month3, day3);
		
    if (b.isBefore(c))  {
		
        return a.isAfter(b) && a.isBefore(c);
			
    
		} else  {
		
        return a.isAfter(b) || a.isBefore(c);
			
    
		}

	}


}