public class GPTCloneBench  {

 public static String decrypt(final String msg)  {
	
    final Pattern regex = Pattern.compile("((\\d\\d)(#)|(\\d))");
		
    final Matcher regexMatcher = regex.matcher(msg);
		
    final StringBuffer sb = new StringBuffer();
		
    while (regexMatcher.find())  {
		
        int c;
			
        if (regexMatcher.group(2) == null)  {
			
            c = Integer.parseInt(regexMatcher.group(1));
				
        
			} else  {
			
            c = Integer.parseInt(regexMatcher.group(2));
				
        
			}
        sb.append((char) (c + 'a' - 1));
			
    
		}
    return sb.toString();
		

	}


}