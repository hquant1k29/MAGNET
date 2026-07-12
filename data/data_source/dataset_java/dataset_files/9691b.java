public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    long days = TimeUnit.MILLISECONDS.convert(millis, TimeUnit.DAYS);
		
    millis -= TimeUnit.DAYS.convert(days, TimeUnit.MILLISECONDS);
		
    long hours = TimeUnit.MILLISECONDS.convert(millis, TimeUnit.HOURS);
		
    millis -= TimeUnit.HOURS.convert(hours, TimeUnit.MILLISECONDS);
		
    long minutes = TimeUnit.MILLISECONDS.convert(millis, TimeUnit.MINUTES);
		
    millis -= TimeUnit.MINUTES.convert(minutes, TimeUnit.MILLISECONDS);
		
    long seconds = TimeUnit.MILLISECONDS.convert(millis, TimeUnit.SECONDS);
		
    StringBuilder sb = new StringBuilder(64);
		
    sb.append(days).append(" Days ").append(hours).append(" Hours ").append(minutes).append(" Minutes ").append(seconds).append(" Seconds");
		
    return sb.toString();
		

	}


}