public class GPTCloneBench  {

public static boolean isBetween (int inputMonth, int inputDay, int startMonth, int startDay, int endMonth, int endDay)  {
	
    MonthDay input = MonthDay.of (inputMonth, inputDay);
		
    MonthDay start = MonthDay.of (startMonth, startDay);
		
    MonthDay end = MonthDay.of (endMonth, endDay);
		
    return start.isBefore(end) ? input.isAfter(start) && input.isBefore(end) : input.isAfter(start) || input.isBefore(end);
		

	}


}