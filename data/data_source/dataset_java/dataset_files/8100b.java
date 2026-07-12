public class GPTCloneBench  {

private void type(char character)  {
	
    handleSpecialCharacter(character);
		
    if (!Character.isDigit(character)) {
		
        typeCharacter(Character.isLowerCase(character) ? Character.toUpperCase(character) : character);
			
        if (Character.isUpperCase(character))  {
			
            typeShiftCharacter(character);
				
        
			}
    
		} else  {
		
        typeCharacter(character);
			
    
		}

	}


}