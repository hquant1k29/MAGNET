public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    final Pattern regex = Pattern.compile ("((\\d\\d)(#)|(\\d))");
		
    final Matcher regexMatcher = regex.matcher (msg);
		
    final StringBuffer result = new StringBuffer ();
		
    int temp;
		
    char c;
		
    while (regexMatcher.find ())  {
		
        if (regexMatcher.group (2) == null)  {
			
            temp = Integer.parseInt (regexMatcher.group (1));
				
        
			} else  {
			
            temp = Integer.parseInt (regexMatcher.group (2));
				
        
			}
        c = (char) (temp + 'a' - 1);
			
        result.append (c);
			
    
		}
    return result.toString ();
		

	}


}