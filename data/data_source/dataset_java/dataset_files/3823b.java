public class GPTCloneBench  {

public static String getDurationBreakdown (long millis)  {
	
    String [] units =  {
		" Hours ", " Minutes ", " Seconds "
		};
    Long [] values = new Long [units.length];
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException ("Duration must be greater than zero!");
			
    
		}
    values [0] = TimeUnit.MILLISECONDS.toHours (millis);
		
    millis -= TimeUnit.HOURS.toMillis (values [0]);
		
    values [1] = TimeUnit.MILLISECONDS.toMinutes (millis);
		
    millis -= TimeUnit.MINUTES.toMillis (values [1]);
		
    values [2] = TimeUnit.MILLISECONDS.toSeconds (millis);
		    StringBuilder builder = new StringBuilder (64);
		
    boolean valuePrinted = false;
		
    for (int i = 0;
		
    i < units.length;
		 i ++)  {
		
        if (! valuePrinted && values [i] != 0) valuePrinted = true;
			
        if (valuePrinted)  {
			
            builder.append (values [i]);
				
            builder.append (units [i]);
				
        
			}
    
		}
    return (builder.toString ());
		

	}


}