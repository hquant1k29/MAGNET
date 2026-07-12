public class GPTCloneBench  {

public void type (char character)  {
	
    if (Character.isLetter(character))  {
		
        boolean isUpperCase = Character.isUpperCase(character);
			
        if (isUpperCase)  {
			
            doType (VK_SHIFT, character);
				
        
			} else  {
			
            doType (character);
				
        
			}
    
		}

	}


}