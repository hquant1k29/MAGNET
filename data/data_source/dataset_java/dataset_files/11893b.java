public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Negative duration!");
			
    
		}
    long days = TimeUnit.MILLISECONDS.toDays(millis);
		
    long hours = TimeUnit.MILLISECONDS.toHours(TimeUnit.MILLISECONDS.toHours(millis));
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(TimeUnit.MILLISECONDS.toMinutes(millis) % TimeUnit.HOURS.toMinutes(1));
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis % TimeUnit.MINUTES.toSeconds(1));
		
    return String.format("%d Days %d Hours %d Minutes %d Seconds", days, hours, minutes, seconds);
		

	}


}