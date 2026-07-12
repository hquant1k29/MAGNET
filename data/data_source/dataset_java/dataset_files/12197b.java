public class GPTCloneBench  {

public String getLongestSubstring(String s)  {
	
   if (s.isEmpty()) return null;
		
   int longestStart = 0, longestEnd = 0;
		
   int start = 0;
		
   for (int i = 1;
		 i < s.length();
		 ++i)  {
		
       if (s.charAt(i) != s.charAt(i - 1))  {
			
           if (i - start > longestEnd - longestStart)  {
				
               longestStart = start;
					
               longestEnd = i;
					
           
				}
           start = i;
				
       
			}
   
		}
   return s.substring(longestStart, longestEnd);
		

	}


}