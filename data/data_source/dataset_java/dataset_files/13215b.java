public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
      if (millis < 0)  {
		
        throw new IllegalArgumentException();
			
      
		}
      long hours = millis / (60 * 60 * 1000);
		
      long minutes = (millis % (60 * 60 * 1000)) / (60 * 1000);
		
      long seconds = ((millis % (60 * 60 * 1000)) % (60 * 1000)) / 1000;
		      return String.format("%02d:%02d:%02d", hours, minutes, seconds);
		

	}


}