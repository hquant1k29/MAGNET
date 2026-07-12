public class GPTCloneBench  {

public void type4(String text)  {
	
    char c;
		
    for (int ii = 0;
		
    ii < text.length ();
		 ii ++)  {
		
        c = text.charAt (ii);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey3 (c);
				
        
			} else  {
			
            typeAsciiCode3 (c);
				
        
			}
    
		}

	}


}