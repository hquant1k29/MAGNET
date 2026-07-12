public class GPTCloneBench  {

public void type(String text)  {
	
    Spliterator<Character> spliterator = text.chars().mapToObj(c -> (char)c).spliterator();
		
    spliterator.forEachRemaining(c ->  {
		
        if (c <= 31 || c == 129)  {
			
            pressControlKey (c);
				
        
			} else  {
			
            typeAsciiCode (c);
				
        
			}
    
		});
		

	}


}