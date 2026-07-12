public class GPTCloneBench  {

// Implementation 6
public void type(String text)  {
	
    int i = 0;
		
    while (i < text.length())  {
		
        char c = text.charAt(i++);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			} else  {
			
            typeAsciiCode(c);
				
        
			}
    
		}

	}


}