public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    long hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis - TimeUnit.HOURS.toMillis(hours));
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis - TimeUnit.HOURS.toMillis(hours) - TimeUnit.MINUTES.toMillis(minutes));
		
    return String.format("%02d Hours %02d Minutes %02d Seconds", hours, minutes, seconds);
		

	}


}