public class GPTCloneBench  {

 public static String getDurationBreakdown (long millisecond)  {
	
    if (millisecond < 0)  {
		
        throw new IllegalArgumentException ("Duration must be greater than zero!");
			
    
		}
    long years = TimeUnit.MILLISECONDS.toYears(millisecond);
		
    millisecond -= TimeUnit.YEARS.toMillis(years);
		
    long days = TimeUnit.MILLISECONDS.toDays(millisecond);
		
    millisecond -= TimeUnit.DAYS.toMillis(days);
		
    long hours = TimeUnit.MILLISECONDS.toHours(millisecond);
		
    millisecond -= TimeUnit.HOURS.toMillis(hours);
		
    long minutes = TimeUnit.MILLISECONDS.toMinutes(millisecond);
		
    millisecond -= TimeUnit.MINUTES.toMillis(minutes);
		
    long seconds = TimeUnit.MILLISECONDS.toSeconds(millisecond);
		    StringBuilder strBuilder = new StringBuilder(64);
		
    strBuilder.append(years);
		
    strBuilder.append(" Years, ");
		
    strBuilder.append(days);
		
    strBuilder.append(" Days, ");
		
    strBuilder.append(hours);
		
    strBuilder.append(" Hours, ");
		
    strBuilder.append(minutes);
		
    strBuilder.append(" Minutes, ");
		
    strBuilder.append(seconds);
		
    strBuilder.append(" Seconds");
		
    return strBuilder.toString();
		

	}


}