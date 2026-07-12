public class GPTCloneBench  {

 private static String merge (String...strings)  {
	
    final StringBuilder sb = new StringBuilder();
		
    int maxLen = 0;
		
    for (String s : strings)  {
		
        maxLen = Math.max(maxLen, s.length());
			
    
		}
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