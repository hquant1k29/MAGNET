public class GPTCloneBench  {

public void type(String text)  {
	
    Iterator<Character> iterator = text.chars().mapToObj(e -> (char)e).iterator();
		
    while(iterator.hasNext())  {
		
        char c = iterator.next();
			
        if(c <= 31 || c == 129)  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		}

	}


}