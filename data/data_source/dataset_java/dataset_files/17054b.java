public class GPTCloneBench  {

private static String join(String delimiter, String...parts)  {
	
    StringBuilder builder = new StringBuilder ();
		
    for (String part : parts)  {
		
        if (! part.isEmpty ())  {
			
            builder.append(delimiter).append(part);
				
        
			}
    
		}
    return builder.substring(delimiter.length());
		

	}


}