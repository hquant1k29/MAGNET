public class GPTCloneBench  {

  public String getLongestSubstring (String s)  {
	
    if (s.length() == 0) return null;
		
    char currChar = s.charAt(0);
		
    int startIndex = 0;
		
    int endIndex = 0;
		
    String longestString = "" + currChar;
		
    int longestLength = 1;
		
    for (int i = 1;
		 i < s.length();
		 i++)  {
		
        if (s.charAt(i) == currChar)  {
			
            endIndex = i;
				
            String subString = s.substring(startIndex, endIndex+1);
				
            if (subString.length() > longestLength)  {
				
                longestLength = subString.length();
					
                longestString = subString;
					
            
				}
        
			} else  {
			
            currChar = s.charAt(i);
				
            startIndex = i;
				
        
			}
    
		}
    return longestString;
		

	}


}