public class GPTCloneBench  {

 public void type (String text)  {
	
    char c;
		
    int keyCode;
		
    for (int ii = 0;
		 ii < text.length ();
		 ii++)  {
		
        c = text.charAt (ii);
			
        if (c <= 0x1F || c == 129)  {
			
            keyCode = (int) c;
				
            pressControlKey (keyCode);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}