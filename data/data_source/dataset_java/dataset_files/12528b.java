public class GPTCloneBench  {

public static boolean isBetween (int cM, int cD, int fM, int fD, int uM, int uD)  {
	
    MonthDay c = MonthDay.of (cM, cD);
		
    MonthDay f = MonthDay.of (fM, fD);
		
    MonthDay u = MonthDay.of (uM, uD);
		
    boolean range = f.isBefore(u) ? c.isAfter(f) && c.isBefore(u) : c.isAfter(f) || c.isBefore(u);
		
    return range;
		

	}


}