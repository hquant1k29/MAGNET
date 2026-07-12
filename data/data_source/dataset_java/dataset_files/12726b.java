public class GPTCloneBench  {

public static boolean isBetween (int curMonth, int curDay, int firstMonth, int firstDay, int endMonth, int endDay)  {
	
    MonthDay cur = MonthDay.of (curMonth, curDay);
		
    MonthDay first = MonthDay.of (firstMonth, firstDay);
		
    MonthDay end = MonthDay.of (endMonth, endDay);
		
    return first.isBefore(end) ? cur.isAfter(first) && cur.isBefore(end) : cur.isAfter(first) || cur.isBefore(end);
		

	}


}