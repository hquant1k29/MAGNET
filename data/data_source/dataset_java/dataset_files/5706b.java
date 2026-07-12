public class GPTCloneBench  {

public static String getDurationBreakdown (long millis)  {
	
    String [] units =  {
		" Days ", " Hours ", " Minutes ", " Seconds "
		};
    Long [] values = new Long [units.length];
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException ("Duration must be greater than zero!");
			
    
		}
    values [0] = TimeUnit.MILLISECONDS.toDays (millis);
		
    long days_millis = TimeUnit.DAYS.toMillis (values [0]);
		
    millis -= days_millis;
		
    values [1] = TimeUnit.MILLISECONDS.toHours (millis);
		
    long hours_millis = TimeUnit.HOURS.toMillis (values [1]);
		
    millis -= hours_millis;
		
    values [2] = TimeUnit.MILLISECONDS.toMinutes (millis);
		
    long minutes_millis = TimeUnit.MINUTES.toMillis (values [2]);
		
    millis -= minutes_millis;
		
    values [3] = TimeUnit.MILLISECONDS.toSeconds (millis);
		
    StringBuilder sb = new StringBuilder (64);
		
    boolean startPrinting = false;
		
    for (int i = 0;
		
    i < units.length;
		 i ++)  {
		
        if (! startPrinting && values [i] != 0) startPrinting = true;
			
        if (startPrinting)  {
			
            sb.append (values [i]);
				
            sb.append (units [i]);
				
        
			}
    
		}
    return (sb.toString ());
		

	}


}