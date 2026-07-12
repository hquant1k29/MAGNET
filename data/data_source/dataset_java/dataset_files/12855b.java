public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    HashMap<Long, String> timeFormat = new LinkedHashMap<>();
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    timeFormat.put(TimeUnit.MILLISECONDS.toDays(millis), " Days ");
		
    millis -= TimeUnit.DAYS.toMillis(timeFormat.keySet().iterator().next());
		
    timeFormat.put(TimeUnit.MILLISECONDS.toHours(millis), " Hours ");
		
    millis -= TimeUnit.HOURS.toMillis(timeFormat.keySet().iterator().next());
		
    timeFormat.put(TimeUnit.MILLISECONDS.toMinutes(millis), " Minutes ");
		
    millis -= TimeUnit.MINUTES.toMillis(timeFormat.keySet().iterator().next());
		
    timeFormat.put(TimeUnit.MILLISECONDS.toSeconds(millis), " Seconds ");
		
    StringBuilder stringBuilder = new StringBuilder();
		
    timeFormat.forEach((k, v) ->  {
		
        if (k != 0)  {
			
            stringBuilder.append(k);
				
            stringBuilder.append(v);
				
        
			}
    
		});
		
    return stringBuilder.toString();
		

	}


}