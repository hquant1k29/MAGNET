public class GPTCloneBench  {

 public static String getDurationBreakdown (long millisecs)  {
	
    if (millisecs < 0)  {
		
        throw new IllegalArgumentException ("Duration must be greater than zero!");
			
    
		}
    long years = TimeUnit.MILLISECONDS.toYears(millisecs);
		
    millisecs -= TimeUnit.YEARS.toMillis(years);
		
    long days = TimeUnit.MILLISECONDS.toDays(millisecs);
		
    millisecs -= TimeUnit.DAYS.toMillis(days);
		
    long hours = TimeUnit.MILLISECONDS.toHours(millisecs);
		
    millisecs -= TimeUnit.HOURS.toMillis(hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millisecs);
		
    millisecs -= TimeUnit.MINUTES.toMillis(minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millisecs);
		
    
    StringBuilder sbDuration = new StringBuilder(64);
		
    sbDuration.append(years);
		
    sbDuration.append(" Years, ");
		
    sbDuration.append(days);
		
    sbDuration.append(" Days, ");
		
    sbDuration.append(hours);
		
    sbDuration.append(" Hours, ");
		
    sbDuration.append(minutes);
		
    sbDuration.append(" Minutes, ");
		
    sbDuration.append(seconds);
		
    sbDuration.append(" Seconds");
		
    return sbDuration.toString();
		

	}


}