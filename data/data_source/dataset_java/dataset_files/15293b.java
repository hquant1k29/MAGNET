public class GPTCloneBench  {

public static boolean isBetween (int cMonth, int cDay, int fMonth, int fDay, int uMonth, int uDay)  {
	
    MonthDay monthDayCurrent = MonthDay.of (cMonth, cDay);
		
    MonthDay monthDayFrom = MonthDay.of (fMonth, fDay);
		
    MonthDay monthDayUntil = MonthDay.of (uMonth, uDay);
		
    return monthDayFrom.isBefore(monthDayUntil) ? monthDayCurrent.isAfter(monthDayFrom) && monthDayCurrent.isBefore(monthDayUntil) : monthDayCurrent.isAfter(monthDayFrom) || monthDayCurrent.isBefore(monthDayUntil);
		

	}


}