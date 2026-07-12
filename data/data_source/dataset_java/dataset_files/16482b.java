public class GPTCloneBench  {

// Implementation 8
public void type(String text)  {
	
    text.codePoints().forEach(c ->  {
		
        if (c <= 31 || c == 129)  {
			
            pressControlKey((char) c);
				
        
			} else  {
			
            typeAsciiCode((char) c);
				
        
			}
    
		});
		

	}


}