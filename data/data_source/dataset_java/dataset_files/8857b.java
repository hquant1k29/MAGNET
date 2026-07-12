public class GPTCloneBench  {

 public String getLongestSubstring (String s)  {
	
    if (s.length () == 0) return null;
		
    int currentLength = 1;
		
    String longestString = "" + s.charAt (0);
		
    int longestLength = 1;
		
    for (int i = 1;
		 i < s.length ();
		 i++)  {
		
        if (s.charAt (i) == s.charAt (i - 1))  {
			
            currentLength ++;
				            if (currentLength > longestLength)  {
				
                longestLength = currentLength;
					
                longestString = s.substring (i - longestLength + 1, i + 1);
					
            
				}
        
			} else  {
			
            currentLength = 1;
				
        
			}
    
		}
    return longestString;
		

	}


}