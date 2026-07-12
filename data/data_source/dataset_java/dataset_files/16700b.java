public class GPTCloneBench  {

private void pressOrType(char c)  {
	
    if (c <= 31 || c == 129)  {
		
        pressControlKey(c);
			
    
		} else  {
		
        typeAsciiCode(c);
			
    
		}

	}


}