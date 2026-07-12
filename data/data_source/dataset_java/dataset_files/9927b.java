public class GPTCloneBench  {

public String getLongestSubstring(String s)  {
	
    if (s == null || s.equals("")) return null;
		
    int i = 0, j = 0, maxlen = 0, start = 0;
		
    while (j < s.length())  {
		
        if (s.charAt(i) != s.charAt(j))  {
			
            if (j - i > maxlen)  {
				 maxlen = j - i;
					 start = i;
					 
				}
            i = j;
				
        
			}
        j++;
			
    
		}
    return s.substring(start, start + maxlen);
		

	}


}