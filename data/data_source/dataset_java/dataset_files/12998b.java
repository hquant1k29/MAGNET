public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    int maxLen = 0;
		
    for (String s : strings)  {
		
        maxLen = Math.max(maxLen, s.length());
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < maxLen;
		 i++)  {
		
        for (String s : strings)  {
			
            if (i < s.length())  {
				
                sb.append(s.charAt(i));
					
            
				}
        
			}
    
		}
    return sb.toString();
		

	}


}