public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0)  {
		
        return "Duration must be greater than zero!";
			
    
		}
    long days = TimeUnit.MILLISECONDS.toDays(millis);
		
    if (days > 0) millis -= TimeUnit.DAYS.toMillis(days);
		
    long hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    if (hours > 0) millis -= TimeUnit.HOURS.toMillis(hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
		
    if (minutes > 0) millis -= TimeUnit.MINUTES.toMillis(minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis);
		
    return String.format("%d Days %d Hours %d Minutes %d Seconds", days, hours, minutes, seconds);
		

	}


}