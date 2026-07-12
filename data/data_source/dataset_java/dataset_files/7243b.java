public class GPTCloneBench  {

 public void type(String text)  {
	
    char c;
		
    int length = text.length();
		    int i = 0;
		
    while (i < length)  {
		
        c = text.charAt(i);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			}
        else  {
			
            typeAsciiCode(c);
				
        
			}
        i++;
			
    
		}

	}


}