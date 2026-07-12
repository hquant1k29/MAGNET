public class GPTCloneBench  {

 public static String nameManipulate (final String nonJavaManipulate)  {
	
    final StringBuilder nameBuilder = new StringBuilder ();
		
    boolean capitalizeNextChar = false;
		
    boolean first = true;
		
    for (int i = 0;
		
    i < nonJavaManipulate.length ();
		 i ++)  {
		
        final char c = nonJavaManipulate.charAt (i);
			
        if (! Character.isLetterOrDigit (c))  {
			
            if (! first)  {
				
                capitalizeNextChar = true;
					
            
				}
        
			} else  {
			
            nameBuilder.append (capitalizeNextChar ? Character.toUpperCase (c) : Character.toLowerCase (c));
				
            capitalizeNextChar = false;
				
            first = false;
				
        
			}
    
		}
    return nameBuilder.toString ();
		

	}


}