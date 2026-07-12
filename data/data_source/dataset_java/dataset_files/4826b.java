public class GPTCloneBench  {

public static String toJavaMethodName (final String foreignMethodName)  {
	
    final StringBuilder nameBuilder = new StringBuilder ();
		
    boolean capitalize = false;
		
    boolean first = true;
		
    for (int i = 0;
		
    i < foreignMethodName.length ();
		 i ++)  {
		
        final char c = foreignMethodName.charAt (i);
			
        if (! Character.isLetterOrDigit (c))  {
			
            if (! first)  {
				
                capitalize = true;
					
            
				}
        
			} else  {
			
            nameBuilder.append (capitalize ? Character.toUpperCase (c) : Character.toLowerCase (c));
				
            capitalize = false;
				
            first = false;
				
        
			}
    
		}
    return nameBuilder.toString ();
		

	}


}