public class GPTCloneBench  {

 public static String getDurationBreakdown(long milliseconds)  {
	
    if (milliseconds < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}    long years = TimeUnit.MILLISECONDS.toYears(milliseconds);
		
    milliseconds -= TimeUnit.YEARS.toMillis(years);
		
    long days = TimeUnit.MILLISECONDS.toDays(milliseconds);
		
    milliseconds -= TimeUnit.DAYS.toMillis(days);
		
    long hours = TimeUnit.MILLISECONDS.toHours(milliseconds);
		
    milliseconds -= TimeUnit.HOURS.toMillis(hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(milliseconds);
		
    milliseconds -= TimeUnit.MINUTES.toMillis(minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(milliseconds);
		    StringBuilder durationBreakdown = new StringBuilder(64);
		
    durationBreakdown.append(years);
		
    durationBreakdown.append(" Years, ");
		
    durationBreakdown.append(days);
		
    durationBreakdown.append(" Days, ");
		
    durationBreakdown.append(hours);
		
    durationBreakdown.append(" Hours, ");
		
    durationBreakdown.append(minutes);
		
    durationBreakdown.append(" Minutes, ");
		
    durationBreakdown.append(seconds);
		
    durationBreakdown.append(" Seconds");
		
    return durationBreakdown.toString();
		

	}


}