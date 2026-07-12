public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    long days, hours, minutes, seconds;
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException();
			
    
		}
    days = TimeUnit.MILLISECONDS.toDays(millis);
		
    hours = TimeUnit.MILLISECONDS.toHours(millis - TimeUnit.DAYS.toMillis(days));
		
    minutes = TimeUnit.MILLISECONDS.toMinutes(millis - TimeUnit.DAYS.toMillis(days) - TimeUnit.HOURS.toMillis(hours));
		
    seconds = TimeUnit.MILLISECONDS.toSeconds(millis - TimeUnit.DAYS.toMillis(days) - TimeUnit.HOURS.toMillis(hours) - TimeUnit.MINUTES.toMillis(minutes));
		    return String.format("%d days, %d hours, %d minutes, %d seconds", days, hours, minutes, seconds);
		

	}


}