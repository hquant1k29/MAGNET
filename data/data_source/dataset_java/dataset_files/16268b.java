public class GPTCloneBench  {

private static String join(String delimiter, String...parts)  {
	
    StringBuilder builder = new StringBuilder ();
		
    for (int i = 0;
		 i < parts.length;
		 i++)  {
		
        if (! parts[i].isEmpty ())  {
			
            builder.append(parts[i]);
				
            if (i < parts.length - 1) builder.append (delimiter);
				
        
			}
    
		}
    return builder.toString ();
		

	}


}