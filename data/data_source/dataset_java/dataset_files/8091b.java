public class GPTCloneBench  {

// Implementation 2
public void type(String text)  {
	
    IntStream.range(0, text.length()).mapToObj(i -> text.charAt(i)).forEach(c ->  {
		
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			} else  {
			
            typeAsciiCode(c);
				
        
			}
    
		});
		

	}


}