public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    String[] units =  {
		" Days ", " Hours ", " Minutes ", " Seconds "
		};
    Long[] values = new Long[units.length];
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    values[0] = TimeUnit.MILLISECONDS.toDays(millis);
		
    values[1] = TimeUnit.MILLISECONDS.toHours(millis % TimeUnit.DAYS.toMillis(1));
		
    values[2] = TimeUnit.MILLISECONDS.toMinutes(millis % TimeUnit.HOURS.toMillis(1));
		
    values[3] = TimeUnit.MILLISECONDS.toSeconds(millis % TimeUnit.MINUTES.toMillis(1));
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < units.length;
		 i++)  {
		
      if(values[i] > 0)  {
			
        sb.append(values[i]).append(units[i]);
				
      
			}
    
		}
    return sb.toString();
		

	}


}