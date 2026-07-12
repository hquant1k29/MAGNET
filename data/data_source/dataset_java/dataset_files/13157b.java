public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    String[] units =  {
		" Days ", " Hours ", " Minutes ", " Seconds "
		};
    List<Long> values = new ArrayList<>();
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    values.add(TimeUnit.MILLISECONDS.toDays(millis));
		
    millis -= TimeUnit.DAYS.toMillis(values.get(0));
		
    values.add(TimeUnit.MILLISECONDS.toHours(millis));
		
    millis -= TimeUnit.HOURS.toMillis(values.get(1));
		
    values.add(TimeUnit.MILLISECONDS.toMinutes(millis));
		
    millis -= TimeUnit.MINUTES.toMillis(values.get(2));
		
    values.add(TimeUnit.MILLISECONDS.toSeconds(millis));
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < units.length;
		 i++)  {
		
        if(values.get(i) > 0)  {
			
            sb.append(values.get(i)).append(units[i]);
				
        
			}
    
		}
    return sb.toString();
		

	}


}