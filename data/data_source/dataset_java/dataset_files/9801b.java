public class GPTCloneBench  {

private static String join (String delimiter, String...parts)  {
	
    String joinedString = "";
		
    for (String part : parts)  {
		
        if (part != null && part.length() > 0)  {
			
            joinedString += part;
				
            if (joinedString.length() > 0)  {
				
                joinedString += delimiter;
					
            
				}
        
			}
    
		}
    return joinedString;
		

	}


}