public class GPTCloneBench  {

 public String getLongestSubstring (String s)  {
	
    if (s.length () == 0) return null;
		
    char currentChar = s.charAt (0);
		
    int startIndex = 0;
		
    int endIndex = 0;
		
    String longestString = "" + currentChar;
		
    int maxLength = 1;
		
    for (int i = 1;
		 i < s.length ();
		 i++)  {
		
        if (s.charAt (i) == currentChar)  {
			
            endIndex = i;
				
            String subString = s.substring (startIndex, endIndex+1);
				
            if (subString.length () > maxLength)  {
				
                maxLength = subString.length ();
					
                longestString = subString;
					
            
				}
        
			} else  {
			
            currentChar = s.charAt (i);
				
            startIndex = i;
				
        
			}
    
		}
    return longestString;
		

	}


}