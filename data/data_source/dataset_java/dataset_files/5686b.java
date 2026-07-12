public class GPTCloneBench  {

public static boolean isBetween (int cMonth, int cDay, int fMonth, int fDay, int uMonth, int uDay)  {
	
    MonthDay c = MonthDay.of(cMonth, cDay);
		
    MonthDay f = MonthDay.of(fMonth, fDay);
		
    MonthDay u = MonthDay.of(uMonth, uDay);
		
    if(f.compareTo(u) <= 0)  {
		
        return (f.compareTo(c) <= 0) && (c.compareTo(u) <= 0);
			
    
		} else  {
		
        return (c.compareTo(u)<=0) || (c.compareTo(f)>=0);
			
    
		}

	}


}