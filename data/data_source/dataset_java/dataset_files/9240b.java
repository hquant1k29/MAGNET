public class GPTCloneBench  {

public void type(String text)  {
	
    int length = text.length();
		
    for (int i = 0;
		 i < length;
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