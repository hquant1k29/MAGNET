public class GPTCloneBench  {

 private static String join (String delimiter, String...parts)  {
	
    if (parts == null || parts.length == 0)  {
		
        return '';
			
    
		}
    StringBuilder builder = new StringBuilder ();
		
    for (int i = 0;
		 i < parts.length;
		 i++)  {
		
        if (! isEmpty (parts[i]))  {
			
            if (i > 0)  {
				
                builder.append (delimiter);
					
            
				}
            builder.append (parts[i]);
				
        
			}
    
		}
    return builder.toString ();
		

	}


}