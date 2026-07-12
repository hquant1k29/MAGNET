public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
      if(millis < 0) {
		
        throw new IllegalArgumentException();
			
      
		}
      long days = TimeUnit.MILLISECONDS.toDays(millis);
		
      long hours = TimeUnit.MILLISECONDS.toHours(millis) - days *24;
		
      long min = TimeUnit.MILLISECONDS.toMinutes(millis) - TimeUnit.MILLISECONDS.toHours(millis)*60;
		
      long sec = TimeUnit.MILLISECONDS.toSeconds(millis) - TimeUnit.MILLISECONDS.toMinutes(millis)*60;
		      return String.format("%d days %d hours %d min %d sec",days, hours, min, sec);
		

	}


}