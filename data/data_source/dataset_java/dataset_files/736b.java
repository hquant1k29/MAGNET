public class GPTCloneBench  {

public static String decodeMessage (final String message)  {
	
    final Pattern infoPattern = Pattern.compile ("((\\d\\d)(#)|(\\d))");
		
    final Matcher infoMatcher = infoPattern.matcher (message);
		
    final StringBuffer outputString = new StringBuffer ();
		
    String temp;
		
    while (infoMatcher.find ())  {
		
        if (infoMatcher.group (2) == null)  {
			
            temp = infoMatcher.group (1);
				
        
			} else  {
			
            temp = infoMatcher.group (2);
				
        
			}
        outputString.append ((char) ((Integer.parseInt (temp) + 'a') - 1));
			
    
		}
    return outputString.toString ();
		

	}


}