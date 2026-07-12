public class GPTCloneBench  {

 public static String getDurationBreakdown (long timeMillis)  {
	
    if (timeMillis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    long years = TimeUnit.MILLISECONDS.toYears(timeMillis);
		
    timeMillis -= TimeUnit.YEARS.toMillis(years);
		
    long days = TimeUnit.MILLISECONDS.toDays(timeMillis);
		
    timeMillis -= TimeUnit.DAYS.toMillis(days);
		
    long hours = TimeUnit.MILLISECONDS.toHours(timeMillis);
		
    timeMillis -= TimeUnit.HOURS.toMillis(hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(timeMillis);
		
    timeMillis -= TimeUnit.MINUTES.toMillis(minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(timeMillis);
		    StringBuilder sBreakdown = new StringBuilder(64);
		
    sBreakdown.append(years);
		
    sBreakdown.append(" Years, ");
		
    sBreakdown.append(days);
		
    sBreakdown.append(" Days, ");
		
    sBreakdown.append(hours);
		
    sBreakdown.append(" Hours, ");
		
    sBreakdown.append(minutes);
		
    sBreakdown.append(" Minutes, ");
		
    sBreakdown.append(seconds);
		
    sBreakdown.append(" Seconds");
		
    return sBreakdown.toString();
		

	}


}