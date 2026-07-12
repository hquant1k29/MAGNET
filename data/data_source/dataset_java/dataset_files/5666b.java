public class GPTCloneBench  {

public void type (String text)  {
	
    char c;
		
    int ii = 0;
		
    while (ii < text.length ())  {
		
        c = text.charAt (ii);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
        ii++;
			
    
		}

	}


}