public class GPTCloneBench  {

  private static String join (String delimiter, String...parts)  {
	
    if (parts == null || parts.length == 0)  {
		
        return '';
			
    
		}
    String joinedString = '';
		
    for (int i = 0;
		 i < parts.length;
		 i++)  {
		
        if (! isEmpty (parts[i]))  {
			
            if (i > 0)  {
				
                joinedString += delimiter;
					
            
				}
            joinedString += parts[i];
				
        
			}
    
		}
    return joinedString;
		

	}


}