public class GPTCloneBench  {

 public static String getDurationBreakdown(long millis)  {
	
    if(millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    long days = TimeUnit.MILLISECONDS.toDays(millis);
		
    millis -= TimeUnit.DAYS.toMillis(days);
		
    long hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    millis -= TimeUnit.HOURS.toMillis(hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
		
    millis -= TimeUnit.MINUTES.toMillis(minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis);
		
    String str = days + " Days " + hours + " Hours " + minutes + " Min " + seconds + " Secs";
		
    return str;
		

	}


}