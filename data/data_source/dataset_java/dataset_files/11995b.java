public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    long days, hours, minutes, seconds;
		
    
    if (millis < 0) throw new IllegalArgumentException();
		    days = TimeUnit.MILLISECONDS.toDays(millis);
		
    millis %= TimeUnit.DAYS.toMillis(1);
		
    hours = TimeUnit.MILLISECONDS.toHours(millis);
		
    millis %= TimeUnit.HOURS.toMillis(1);
		
    minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
		
    millis %= TimeUnit.MINUTES.toMillis(1);
		
    seconds = TimeUnit.MILLISECONDS.toSeconds(millis);
		    return String.format("%d day(s) %d hour(s) %d minute(s) %d second(s)", days, hours, minutes, seconds);
		

	}


}