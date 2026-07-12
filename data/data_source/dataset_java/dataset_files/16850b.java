public class GPTCloneBench  {

private void type(char character)  {
	
    handleSpecialCharacter(character);
		
    typeCharacter(Character.isDigit(character) ? character : Character.toUpperCase(character));
		
    if (Character.isUpperCase(character))  {
		
        typeShiftCharacter(character);
			
    
		}

	}


}