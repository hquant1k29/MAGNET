public class GPTCloneBench  {

public static String getDurationBreakdown (long millis)  {
	
    if (millis < 0)  {
		
        throw new IllegalArgumentException ("Duration must be greater than zero!");
			
    
		}
    long days = TimeUnit.MILLISECONDS.toDays (millis);
		
    millis -= TimeUnit.DAYS.toMillis (days);
		
    long hours = TimeUnit.MILLISECONDS.toHours (millis);
		
    millis -= TimeUnit.HOURS.toMillis (hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes (millis);
		
    millis -= TimeUnit.MINUTES.toMillis (minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds (millis);
		
    StringBuilder buffer = new StringBuilder (64);
		
    buffer.append (days);
		
    buffer.append (" Days ");
		
    buffer.append (hours);
		
    buffer.append (" Hours ");
		
    buffer.append (minutes);
		
    buffer.append (" Minutes ");
		
    buffer.append (seconds);
		
    buffer.append (" Seconds");
		
    return (buffer.toString ());
		

	}


}