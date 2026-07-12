public class GPTCloneBench  {

public void type (String text)  {
	
    text.chars().forEachOrdered(c ->  {
		
        if (c <= 31 || c == 129)  {
			
            pressControlKey ((char) c);
				
        
			} else  {
			
            typeAsciiCode ((char) c);
				
        
			}
    
		});
		

	}


}