public class GPTCloneBench  {

 public static String decrypt(final String msg)  {
	
    final Pattern pattern = Pattern.compile("((\\d\\d)(#)|(\\d))");
		
    final Matcher matcher = pattern.matcher(msg);
		
    StringBuilder result = new StringBuilder();
		
    String c;
		
    while (matcher.find())  {
		
        if (matcher.group(2) == null)  {
			
            c = matcher.group(1);
				
        
			} else  {
			
            c = matcher.group(2);
				
        
			}
        int charInt = ((Integer.parseInt(c) + 'a') - 1);
			
        result.append((char) charInt);
			
    
		}
    return result.toString();
		

	}


}