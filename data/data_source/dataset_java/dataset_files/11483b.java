public class GPTCloneBench  {

	public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0) {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    long days = TimeUnit.MILLISECONDS.toDays(millis);
		
    millis -= TimeUnit.DAYS.toMillis(days);
		
    long hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    millis -= TimeUnit.HOURS.toMillis(hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
		
    millis -= TimeUnit.MINUTES.toMillis(minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis);
		
 
    StringBuilder sb = new StringBuilder(64);
		
    if (days == 0 && hours > 0) sb.append(hours + " Hours ");
		
    if (hours == 0 && minutes > 0) sb.append(minutes + " Minutes ");
		
    if (minutes == 0 && seconds > 0) sb.append(seconds + " Seconds ");
		
    if (seconds == 0 && days > 0) sb.append(days + " Days ");
		
    return sb.toString();
		

	}


}