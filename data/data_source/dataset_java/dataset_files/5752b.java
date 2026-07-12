public class GPTCloneBench  {

private static String join (String delimiter, String...parts)  {
	
    StringBuilder joinedString = new StringBuilder ();
		
    for (String part : parts)  {
		
        if (part != null && part.length() > 0)  {
			
            joinedString.append (part);
				
            if (joinedString.length() > 0)  {
				
                joinedString.append (delimiter);
					
            
				}
        
			}
    
		}
    return joinedString.toString ();
		

	}


}