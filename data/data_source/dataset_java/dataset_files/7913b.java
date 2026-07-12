public class GPTCloneBench  {

 public String getLongestSubstring (String s)  {
	
    if (s.length () == 0) return null;
		
    char currentChar = s.charAt (0);
		
    int startIndex = 0;
		
    int endIndex = 0;
		
    int longestLength = 1;
		
    String longestString = "" + currentChar;
		
    int currLength = 1;
		
    for (int i = 1;
		 i < s.length ();
		 i++)  {
		
        if (s.charAt (i) == currentChar)  {
			
            endIndex ++;
				
            String subString = s.substring (startIndex, endIndex+1);
				
            if (subString.length () > longestLength)  {
				
                longestLength = subString.length ();
					
                longestString = subString;
					
            
				}
        
			} else  {
			
            currentChar = s.charAt (i);
				
            startIndex = i;
				
            currLength = 1;
				
        
			}
    
		}
    return longestString;
		

	}


}