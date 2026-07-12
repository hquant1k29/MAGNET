public class GPTCloneBench  {

 public void type (String text)  {
	
    char c;
		
    int keyCode;
		
    for (int ii = 0;
		 ii < text.length ();
		 ii ++)  {
		
        c = text.charAt (ii);
			
        if (Character.isISOControl (c))  {
			
            keyCode = (int) c;
				
            pressControlKey (keyCode);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}