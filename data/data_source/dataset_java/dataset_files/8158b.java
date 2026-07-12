public class GPTCloneBench  {

 public void type (String text)  {
	
    for (int ii = 0;
		 ii < text.length ();
		 ii++)  {
		
        char c = text.charAt (ii);
			
        if (Character.isISOControl (c) || Character.isWhitespace(c))  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}