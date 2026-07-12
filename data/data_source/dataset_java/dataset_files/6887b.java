public class GPTCloneBench  {

// Implementation 3
public void type(String text)  {
	
    for (char c : text.toCharArray())  {
		
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			} else  {
			
            typeAsciiCode(c);
				
        
			}
    
		}

	}


}