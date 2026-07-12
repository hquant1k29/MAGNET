public class GPTCloneBench  {

public void type(String text)  {
	
    int i = 0;
		
    while (i < text.length())  {
		
        char character = text.charAt(i);
			
        if ((character >= 0 && character <= 31) || character == 129)  {
			
            pressControlKey(character);
				
        
			} else  {
			
            typeAsciiCode(character);
				
        
			}
        i++;
			
    
		}

	}


}