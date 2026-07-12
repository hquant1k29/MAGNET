public class GPTCloneBench  {

private void type(char character)  {
	
    handleSpecialCharacter(character);
		
    typeCharacter(Character.isLowerCase(character) ? Character.toUpperCase(character) : character);
		
    typeShiftCharacter(Character.isUpperCase(character) ? character : null);
		
    typeCharacter(Character.isDigit(character) ? character: null);
		

	}


}