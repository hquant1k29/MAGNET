public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
      if (millis < 0)  {
		
        throw new IllegalArgumentException();
			
      
		}
      long days = (TimeUnit.MILLISECONDS.toDays(millis) > 0) ? TimeUnit.MILLISECONDS.toDays(millis) : 0;
		
      long hours = (TimeUnit.MILLISECONDS.toHours(millis) > 0) ? TimeUnit.MILLISECONDS.toHours(millis) : 0;
		
      long minutes = (TimeUnit.MILLISECONDS.toMinutes(millis) > 0) ? TimeUnit.MILLISECONDS.toMinutes(millis) : 0;
		
      long seconds = (TimeUnit.MILLISECONDS.toSeconds(millis) > 0) ? TimeUnit.MILLISECONDS.toSeconds(millis) : 0;
		
      
      return String.format("%d Days %d Hours %d Minutes %d Seconds", days, hours, minutes, seconds);
		

	}


}