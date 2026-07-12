public class GPTCloneBench  {

 public void type (String text)  {
	
    char c;
		
    for (int ii = 0;
		
    ii < text.length ();
		 ii ++)  {
		
        c = text.charAt (ii);
			
        if (c < 32 || c == '\u007F')  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}