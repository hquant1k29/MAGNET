public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
  if (millis < 0) throw new IllegalArgumentException();
		
  long hours = TimeUnit.MILLISECONDS.toHours(millis);
		
  long remainder = millis - TimeUnit.HOURS.toMillis(hours);
		
  long minutes = TimeUnit.MILLISECONDS.toMinutes(remainder);
		
  remainder -= TimeUnit.MINUTES.toMillis(minutes);
		
  long seconds = TimeUnit.MILLISECONDS.toSeconds(remainder);
		
  
  return String.format("%d hours, %d minutes, and %d seconds", hours, minutes, seconds);
		

	}


}