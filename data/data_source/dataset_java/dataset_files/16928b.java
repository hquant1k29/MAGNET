public class GPTCloneBench  {

 public static String merge (String...strings)  {
	 
    StringBuilder mergedString = new StringBuilder();
		
    int maxLength = 0;
		 
    for (String s : strings)  {
		
        if (s.length() > maxLength)  {
			
            maxLength = s.length();
				
        
			}
    
		}
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		 
        for (int k = 0;
			 k < strings.length;
			 k++)  {
			
            if (strings[k].length() > i)  {
				
                mergedString.append(strings[k].charAt(i));
					
            
				}
        
			} 
    
		} 
    return mergedString.toString();
		 

	}


}