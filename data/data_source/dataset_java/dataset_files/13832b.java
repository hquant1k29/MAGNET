public class GPTCloneBench  {

 public static String longestSequenceOfChar(String str)  {
	
    int longestR = 0;
		
    String longest = "";
		    for (int i = 0;
		 i < str.length() - 1;
		 i++)  {
		
        char current = str.charAt(i);
			
        int length = 1;
			        for (int j = i + 1;
			 j < str.length();
			 j++)  {
			
            char ahead = str.charAt(j);
				
            if (current == ahead)  {
				
                length++;
					
            
				} else  {
				
                break;
					
            
				}
        
			}
        if (length > longestR)  {
			
            longestR = length;
				
            longest = str.substring(i, i + longestR);
				
        
			}
    
		}
    return longest;
		

	}


}