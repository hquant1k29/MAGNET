public class GPTCloneBench  {

public static boolean isBetween (int month1, int day1, int month2, int day2, int month3, int day3)  {
	
    MonthDay one = MonthDay.of (month1, day1);
		
    MonthDay two = MonthDay.of (month2, day2);
		
    MonthDay three = MonthDay.of (month3, day3);
		
    if (two.compareTo (three) <= 0)  {
		
        return two.compareTo (one) <= 0 && one.compareTo (three) <= 0;
			
    
		} else  {
		
        return one.compareTo (three) <= 0 || one.compareTo (two) >= 0;
			
    
		}

	}


}