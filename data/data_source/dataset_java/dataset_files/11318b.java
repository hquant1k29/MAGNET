public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if (millis < 0) throw new IllegalArgumentException();
		
    long hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millis % TimeUnit.HOURS.toMillis(1));
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millis % TimeUnit.MINUTES.toMillis(1));
		
    return String.format("%02d:%02d:%02d", hours, minutes, seconds);
		

	}


}