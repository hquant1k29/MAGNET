public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    if(millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    return new java.text.SimpleDateFormat("HH:mm:ss:SSS").format(new java.util.Date (millis));
		

	}


}