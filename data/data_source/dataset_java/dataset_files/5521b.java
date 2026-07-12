public class GPTCloneBench  {

public String getLongestSubstring (String s)  {
	
    if (s.length () == 0) return null;
		
    char currentChar = s.charAt (0);
		
    String longestString = "" + currentChar;
		
    StringBuilder runningString = new StringBuilder();
		
    runningString.append(currentChar);
		
    int currentLongestLength = 1;
		
    for (int i = 1;
		
    i < s.length ();
		 i ++)  {
		
        if (s.charAt (i) == currentChar)  {
			
            runningString.append(currentChar);
				
            if (runningString.length () > longestString.length ())  {
				
                currentLongestLength ++;
					
                longestString = runningString.toString();
					
            
				}
        
			} else  {
			
            runningString = new StringBuilder(String.valueOf(s.charAt(i)));
				
        
			}
    
		}
    return longestString;
		

	}


}