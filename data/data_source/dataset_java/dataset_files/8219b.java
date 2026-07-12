public class GPTCloneBench  {

 public void type (String text)  {
	
    char c;
		
    int keyCode;
		
    for (int ii = 0;
		 ii < text.length();
		 ii++)  {
		
        c = text.charAt(ii);
			
        if (c <= 0x1F || c == 0x7F || c >= 0x80 && c <= 0xA0)  {
			
            keyCode = c;
				
            pressControlKey (keyCode);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}