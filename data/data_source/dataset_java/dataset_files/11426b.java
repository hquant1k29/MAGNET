public class GPTCloneBench  {

 private void type (char character)  {
	
    	if (Character.isLowerCase (character))  {
		
        	handleSpecialCharacter (character);
			
        	typeCharacter (Character.toUpperCase (character));
			
   		
		} else if (Character.isUpperCase (character))  {
		
        	handleSpecialCharacter (character);
			
        	typeShiftCharacter (character);
			
    	
		} else if (Character.isDigit (character))  {
		
        	handleSpecialCharacter (character);
			
        	typeCharacter (character);
			
   		
		}	

	}


}