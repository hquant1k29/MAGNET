public class GPTCloneBench  {

 private void type (char character) {
	
    String validCharacters = "@#$!";
		
    if(validCharacters.contains(character)) {
		
        handleSpecialCharacter(character);
			
    
		}
    else if(Character.isLowerCase(character)) {
		
        typeCharacter(Character.toUpperCase(character));
			
    
		}
    else if(Character.isUpperCase(character)) {
		
        typeShiftCharacter(character);
			
    
		}
    else if(Character.isDigit(character)) {
		
        typeCharacter(character);
			
    
		}

	}


}