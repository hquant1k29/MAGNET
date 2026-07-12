public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Negative duration!");
			
    
		}
    int days = (int)TimeUnit.MILLISECONDS.toDays(millis);
		
    long hours = TimeUnit.MILLISECONDS.toHours(millis) - (days *24);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis) - (TimeUnit.MILLISECONDS.toHours(millis)* 60);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis) - (TimeUnit.MILLISECONDS.toMinutes(millis) *60);
		
    return days + " Days " + hours + " Hours " + minutes + " Minutes " + seconds + " Seconds ";
		

	}


}