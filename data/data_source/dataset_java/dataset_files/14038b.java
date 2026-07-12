public class GPTCloneBench  {

  private void type (char character)  {
	
    	boolean isLowerCase = Character.isLowerCase (character);
		
    	boolean isUpperCase = Character.isUpperCase (character);
		
    	boolean isDigit = Character.isDigit (character);
		
    	handleSpecialCharacter (character);
		
   		
    	if (isLowerCase)  {
		
        	typeCharacter (Character.toUpperCase (character));
			
    	
		}
    	if (isUpperCase)  {
		
        	typeShiftCharacter (character);
			
    	
		}
    	if (isDigit)  {
		
        	typeCharacter (character);
			
    	
		} 

	}


}