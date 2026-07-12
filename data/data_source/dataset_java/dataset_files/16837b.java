public class GPTCloneBench  {

private void type(char character)  {
	
    handleSpecialCharacter(character);
		
    typeCharacter(Character.isLowerCase(character) ? Character.toUpperCase(character) : (Character.isDigit(character) ? character : null));
		
    if (Character.isUpperCase(character))  {
		
        typeShiftCharacter(character);
			
    
		}

	}


}