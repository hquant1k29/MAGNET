public class GPTCloneBench  {

public void type (String text)  {
	
    text.chars()
            .mapToObj(c -> (char) c)
            .forEach(c ->  {
		
                if (c <= 31 || c == 129)  {
			
                    pressControlKey (c);
				
                
			} else  {
			
                    typeAsciiCode (c);
				
                
			}
            
		});
		

	}


}