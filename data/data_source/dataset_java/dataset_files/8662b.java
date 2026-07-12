public class GPTCloneBench  {

  private static String join (String delimiter, String...parts)  {
	
    StringJoiner joiner = new StringJoiner(delimiter);
		
    for (String part : parts)  {
		
        if (! isEmpty (part))  {
			
            joiner.add (part);
				
        
			}
    
		}
    return joiner.toString();
		

	}


}