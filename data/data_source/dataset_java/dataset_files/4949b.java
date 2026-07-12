public class GPTCloneBench  {

 public void type (String text)  {
	
    char c;
		
    for (int ii = 0;
		 ii < text.length ();
		 ii++)  {
		
        c = text.charAt (ii);
			
        if (Character.isISOControl (c) || Character.isWhitespace (c) || c >= 0x80)  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}