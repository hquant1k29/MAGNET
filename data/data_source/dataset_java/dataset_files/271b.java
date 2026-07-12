public class GPTCloneBench  {

public static String getBreakdown (long ms)  {
	
    if (ms < 0)  {
		
        throw new IllegalArgumentException ("Duration must be greater than zero!");
			
    
		}
    long d = TimeUnit.MILLISECONDS.toDays (ms);
		
    ms -= TimeUnit.DAYS.toMillis (d);
		
    long hr = TimeUnit.MILLISECONDS.toHours (ms);
		
    ms -= TimeUnit.HOURS.toMillis (hr);
		
    long min = TimeUnit.MILLISECONDS.toMinutes (ms);
		
    ms -= TimeUnit.MINUTES.toMillis (min);
		
    long sec = TimeUnit.MILLISECONDS.toSeconds (ms);
		
    StringBuilder str = new StringBuilder (64);
		
    str.append (d);
		
    str.append (" Days ");
		
    str.append (hr);
		
    str.append (" Hours ");
		
    str.append (min);
		
    str.append (" Minutes ");
		
    str.append (sec);
		
    str.append (" Seconds");
		
    return (str.toString ());
		

	}


}