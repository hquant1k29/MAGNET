public class GPTCloneBench  {

  private void type (char character)  {
	
   		handleSpecialCharacter(character);
		
    	boolean isLowerCase = Character.isLowerCase (character);
		
    	boolean isUpperCase = Character.isUpperCase (character);
		
    	boolean isDigit = Character.isDigit (character);
		
    	if (isLowerCase)  {
		
       		typeCharacter (Character.toUpperCase (character));
			
    	
		} else if (isUpperCase)  {
		
       		typeShiftCharacter (character);
			
    	
		} else if (isDigit)  {
		
       		typeCharacter (character);
			
   		
		}

	}


}