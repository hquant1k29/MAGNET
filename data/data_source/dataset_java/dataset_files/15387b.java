public class GPTCloneBench  {

	public static final String getDurationBreakdown(long millis)  {
	
    if (millis < 0)  {
		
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
		
    sb.append(seconds + " Seconds ");
		
    if (minutes > 0)  {
		
        sb.insert(0, minutes + " Minutes and ");
			
    
		} 
    if (hours > 0)  {
		
        sb.insert(0, hours + " Hours ");
			
    
		} 
    if (days > 0)  {
		
        sb.insert(0, days + " Days ");
			
    
		} 
    return sb.toString();
		

	}


}