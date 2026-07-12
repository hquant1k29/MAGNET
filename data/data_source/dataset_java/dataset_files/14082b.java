public class GPTCloneBench  {

public void type(String text)  {
	
    int i = 0;
		
    do  {
		
        char c = text.charAt(i);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			} else  {
			
            typeAsciiCode(c);
				
        
			}
        i++;
			
    
		} while (i < text.length());
		

	}


}