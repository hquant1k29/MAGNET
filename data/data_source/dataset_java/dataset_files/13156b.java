public class GPTCloneBench  {

public static boolean isBetween (int xMonth, int xDay, int yMonth, int yDay, int zMonth, int zDay)  {
	
    MonthDay x = MonthDay.of (xMonth, xDay);
		
    MonthDay y = MonthDay.of (yMonth, yDay);
		
    MonthDay z = MonthDay.of (zMonth, zDay);
		
    return y.isBefore(z) ? x.isAfter(y) && x.isBefore(z) : x.isAfter(y) || x.isBefore(z);
		

	}


}