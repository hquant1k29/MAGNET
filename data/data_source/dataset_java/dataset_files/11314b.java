public class GPTCloneBench  {

private static String decrypt (final String s)  {
	    StringBuilder result = new StringBuilder();
		
    Arrays.stream(s.split("#")).forEach(string ->  {
		
        int charIndex = (s.length() > 2 ? 2 : 0);
			
        int charValue = Integer.parseInt(string.substring(0, charIndex)) + 96;
			
        result.append((char) charValue);
			
        if(charIndex < string.length()) {
			
            int remainder = Integer.parseInt(string.substring(charIndex));
				
            result.append((char) (remainder + 1 + 96));
				
        
			}
    
		});
		    return result.toString();
		

	}


}