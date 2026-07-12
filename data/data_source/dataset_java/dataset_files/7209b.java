public class GPTCloneBench  {

 public void type(String text)  {
	
    for (int i = 0;
		 i < text.length();
		 i++)  {
		
        char c = text.charAt(i);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			} else  {
			
            typeAsciiCode(c);
				
        
			}
    
		}

	}


}