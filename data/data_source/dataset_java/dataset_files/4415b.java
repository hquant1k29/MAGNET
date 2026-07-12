public class GPTCloneBench  {

public void type3(String text)  {
	
    char c;
		
    for (int ii = 0;
		
    ii < text.length ();
		 ii ++)  {
		
        c = text.charAt (ii);
			
        if (c <= 31 || c == 129)  {
			
            pressControlKey2 (c);
				
        
			} else  {
			
            typeAsciiCode2 (c);
				
        
			}
    
		}

	}


}