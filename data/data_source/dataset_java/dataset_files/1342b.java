public class GPTCloneBench  {

public static String decode (final String str)  {
	
    final Pattern objPattern = Pattern.compile ("((\\d\\d)(#)|(\\d))");
		
    final Matcher objMatcher = objPattern.matcher (str);
		
    final StringBuffer objString = new StringBuffer ();
		
    String temp;
		
    while (objMatcher.find ())  {
		
        if (objMatcher.group (2) == null)  {
			
            temp = objMatcher.group (1);
				
        
			} else  {
			
            temp = objMatcher.group (2);
				
        
			}
        objString.append ((char) ((Integer.parseInt (temp) + 'a') - 1));
			
    
		}
    return objString.toString ();
		

	}


}