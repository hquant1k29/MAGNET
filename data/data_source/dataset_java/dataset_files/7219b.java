public class GPTCloneBench  {

public void type (String text)  {
	
    Stream.of(text.split(""))
            .map(s -> s.charAt(0))
            .forEach(c ->  {
		
                if (c <= 31 || c == 129)  {
			
                    pressControlKey (c);
				
                
			} else  {
			
                    typeAsciiCode (c);
				
                
			}
            
		});
		

	}


}