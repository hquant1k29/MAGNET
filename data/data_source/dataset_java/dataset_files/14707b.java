public class GPTCloneBench  {

private static String join(String delimiter, String...parts)  {
	
    java.util.StringJoiner joiner = new java.util.StringJoiner(delimiter);
		
    for (String part : parts)  {
		
        if (! part.isEmpty ())  {
			
            joiner.add(part);
				
        
			}
    
		}
    return joiner.toString();
		

	}


}