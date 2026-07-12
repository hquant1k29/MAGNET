public class GPTCloneBench  {

public static String getDurationBreakdown (long millis)  {
	
    String [] units =  {
		" Days ", " Hours ", " Minutes "
		};
    Long [] values = new Long [units.length];
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException ("Duration must be greater than zero!");
			
    
		}
    values [0] = TimeUnit.MILLISECONDS.toDays (millis);
		
    millis -= TimeUnit.DAYS.toMillis (values [0]);
		
    values [1] = TimeUnit.MILLISECONDS.toHours (millis);
		
    millis -= TimeUnit.HOURS.toMillis (values [1]);
		
    values [2] = TimeUnit.MILLISECONDS.toMinutes (millis);
		    StringBuilder strBuilder = new StringBuilder (64);
		
    boolean begginingPrinting = false;
		
    for (int i = 0;
		
    i < units.length;
		 i ++)  {
		
        if (! begginingPrinting && values [i] != 0) begginingPrinting = true;
			
        if (begginingPrinting)  {
			
            strBuilder.append (values [i]);
				
            strBuilder.append (units [i]);
				
        
			}
    
		}
    return (strBuilder.toString ());
		

	}


}