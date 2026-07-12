public class GPTCloneBench  {

 private void type (char character)   {
	
    char upperChar = Character.toUpperCase(character);
		    if(upperChar == '@' || upperChar == '#' || upperChar == '$' || upperChar == '!') {
		
        handleSpecialCharacter(character);
			
    
		}
    else if(Character.isLowerCase(character)) {
		
        typeCharacter(upperChar);
			
    
		}
    else if(Character.isUpperCase(character)) {
		
        typeShiftCharacter(character);
			
    
		}
    else if(Character.isDigit(character)) {
		
        typeCharacter(character);
			
    
		}

	}


}