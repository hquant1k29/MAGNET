public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    final Pattern regex = Pattern.compile ("((\\d\\d)(#)|(\\d))");
		
    final Matcher regexMatcher = regex.matcher (msg);
		
    final StringBuffer result = new StringBuffer ();
		
    int temp;
		
    while (regexMatcher.find ())  {
		
        if (regexMatcher.group (2) == null)  {
			
            temp = Integer.parseInt (regexMatcher.group (1));
				
        
			} else  {
			
            temp = Integer.parseInt (regexMatcher.group (2));
				
        
			}
        result.append ((char) (temp + 'a' - 1));
			
    
		}
    return result.toString ();
		

	}


}