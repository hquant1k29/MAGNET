public class GPTCloneBench  {

 public static String getDurationBreakdown(long millis)  {
	
    long hours, minutes, seconds;
		
    if (millis < 0)  {
		
      throw new IllegalArgumentException();
			
    
		}    hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    millis -= TimeUnit.HOURS.toMillis(hours);
		
    minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
		
    millis -= TimeUnit.MINUTES.toMillis(minutes);
		
    seconds = TimeUnit.MILLISECONDS.toSeconds(millis);
		    return hours + " Hours " + minutes + " Minutes " + seconds + " Seconds";
		

	}


}