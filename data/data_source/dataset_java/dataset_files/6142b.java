public class GPTCloneBench  {

private static String join (String delimiter, String[] parts)  {
	
    StringBuilder builder = new StringBuilder ();
		
    for (String part : parts)  {
		
        if (part != null && !part.isEmpty ())  {
			
            if (builder.length () > 0)  {
				
                builder.append (delimiter);
					
            
				}
            builder.append (part);
				
        
			}
    
		}
    return builder.toString ();
		

	}


}