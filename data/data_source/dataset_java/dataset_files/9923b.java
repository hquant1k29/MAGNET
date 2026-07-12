public class GPTCloneBench  {

public static String getDurationBreakdown (long millis)  {
	
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    long days = TimeUnit.MILLISECONDS.toDays(millis);
		
    millis = millis % TimeUnit.DAYS.toMillis(1);
		
    long hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    millis = millis % TimeUnit.HOURS.toMillis(1);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
		
    millis = millis % TimeUnit.MINUTES.toMillis(1);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis);
		
    return (days + " Days " + hours + " Hours " + minutes + " Minutes " + seconds + " Seconds");
		

	}


}