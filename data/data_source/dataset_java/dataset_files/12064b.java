public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0)  {
		
        throw new IllegalArgumentException();
			
    
		}
    long days = TimeUnit.MILLISECONDS.toDays (millis);
		
    long hours = TimeUnit.MILLISECONDS.toHours (millis);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis);
		
  
    return days + " days, " + hours + " hours, " + minutes + " minutes, " + seconds + " seconds";
		

	}


}