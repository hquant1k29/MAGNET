public class GPTCloneBench  {

public void type (char character)  {
	
    if (Character.isLetterOrDigit(character))  {
		
        doType (character);
			
    
		} else  {
		
        throw new IllegalArgumentException ("Cannot type character " + character);
			
    
		}

	}


}