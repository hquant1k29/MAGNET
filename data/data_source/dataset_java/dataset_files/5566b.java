public class GPTCloneBench  {

public void type(String text)  {
	
    char c;
		
    int len = text.length();
		
    while (len > 0)  {
		
        c = text.charAt(len - 1);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			} else  {
			
            typeAsciiCode(c);
				
        
			}
        len--;
			
    
		}

	}


}