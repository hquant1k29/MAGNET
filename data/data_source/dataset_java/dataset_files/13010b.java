public class GPTCloneBench  {

public static boolean isBetween (int a, int b, int c, int d, int e, int f)  {
	
    MonthDay ab = MonthDay.of (a, b);
		
    MonthDay cd = MonthDay.of (c, d);
		
    MonthDay ef = MonthDay.of (e, f);
		
    return cd.isBefore(ef) ? ab.isAfter(cd) && ab.isBefore(ef) : ab.isAfter(cd) || ab.isBefore(ef);
		

	}


}