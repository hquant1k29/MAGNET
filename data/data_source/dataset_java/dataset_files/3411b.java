public class GPTCloneBench  {

public static boolean isBetween (int firstMonth, int firstDay, int secondMonth, int secondDay, int thirdMonth, int thirdDay)  {
	
    MonthDay first = MonthDay.of (firstMonth, firstDay);
		
    MonthDay second = MonthDay.of (secondMonth, secondDay);
		
    MonthDay third = MonthDay.of (thirdMonth, thirdDay);
		
    if (second.compareTo (third) <= 0)  {
		
        return second.compareTo (first) <= 0 && first.compareTo (third) <= 0;
			
    
		} else  {
		
        return first.compareTo (third) <= 0 || first.compareTo (second) >= 0;
			
    
		}

	}


}