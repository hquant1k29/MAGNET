public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
  String hms = String.format("%02d:%02d:%02d", MILLISECONDS.toHours(millis),
   MILLISECONDS.toMinutes(millis) % TimeUnit.HOURS.toMinutes(1),
   MILLISECONDS.toSeconds(millis) % TimeUnit.MINUTES.toSeconds(1));
		
  return hms;
		

	}


}