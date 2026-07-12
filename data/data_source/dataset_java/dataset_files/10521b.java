public class GPTCloneBench  {

 public static String merge (String...strings)  {
	
    StringBuilder result = new StringBuilder ();
		 
    int maxLength = 0;
		 
    for (String s : strings)  {
		
        if (s.length() > maxLength)
            maxLength = s.length();
			
    
		}
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		 
        for (String s : strings)  {
			
            if (s.length() > i)  {
				
                char c = s.charAt(i);
					
                result.append(c);
					
            
				}
        
			}
    
		}
    return result.toString();
		

	}


}