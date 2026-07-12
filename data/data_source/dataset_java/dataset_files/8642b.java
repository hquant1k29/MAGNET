public class GPTCloneBench  {

 public void type (String text)  {
	
    for (int ii = 0;
		 ii < text.length ();
		 ii++)  {
		
        char c = text.charAt (ii);
			
        if ((c >= 0 && c <= 31) || (c == 129))  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}