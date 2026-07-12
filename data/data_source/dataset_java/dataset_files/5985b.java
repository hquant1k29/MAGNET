public class GPTCloneBench  {

public void type (Character[] text)  {
	
    char c;
		
    for (int ii = 0;
		
    ii < text.length ();
		 ii ++)  {
		
        c = text[ii];
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}