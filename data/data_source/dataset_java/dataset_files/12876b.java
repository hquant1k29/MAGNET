public class GPTCloneBench  {

 public String getLongestSubstring(String s)  {
	
    if (s.length() == 0) return null;
		
    String longestString = "" + s.charAt(0);
		
    int currentLength = 1;
		
    int longestLength = 1;
		
    int startIndex = 0;
		
    int endIndex= 0;
		
    for (int i = 1;
		 i < s.length();
		 i++)  {
		
        if (s.charAt(i) == s.charAt(i - 1))  {
			
            endIndex = i;
				
            currentLength ++;
				
            if (currentLength > longestLength)  {
				
                longestLength = currentLength;
					
                longestString = s.substring(startIndex, endIndex + 1);
					
            
				}
        
			}
        else  {
			
            currentLength = 1;
				
            startIndex = i;
				
        
			}
    
		}
    return longestString;
		

	}


}