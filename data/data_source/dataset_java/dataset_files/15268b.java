public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    final long hr = TimeUnit.MILLISECONDS.toHours(millis);
		
    final long min = TimeUnit.MILLISECONDS.toMinutes(millis - TimeUnit.HOURS.toMillis(hr));
		
    final long sec = TimeUnit.MILLISECONDS.toSeconds(millis - TimeUnit.HOURS.toMillis(hr) - TimeUnit.MINUTES.toMillis(min));
		
    return String.format("%02d Hours %02d Minutes %02d Seconds", hr, min, sec);
		

	}


}