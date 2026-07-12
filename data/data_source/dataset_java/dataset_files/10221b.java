public class GPTCloneBench  {

public static boolean isBetween (int m1, int d1, int m2, int d2, int m3, int d3)  {
	
    MonthDay date1 = MonthDay.of (m1, d1);
		
    MonthDay date2 = MonthDay.of (m2, d2);
		
    MonthDay date3 = MonthDay.of (m3, d3);
		
    return date2.isBefore(date3) ? date1.isAfter(date2) && date1.isBefore(date3) : date1.isAfter(date2) || date1.isBefore(date3);
		

	}


}