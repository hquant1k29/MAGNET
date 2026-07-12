public class GPTCloneBench  {

public void type (String text)  {
	
    int c;
		
    for (int ii = 0;
		
    ii < text.length ();
		 ii ++)  {
		
        c = (int) text.charAt (ii);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}