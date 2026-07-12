public class GPTCloneBench  {

private void type (char character) {
	
    handleSpecialCharacter (character);
		
    if (Character.isUpperCase (character))  {
		
        typeShiftCharacter (character);
			
    
		}
    if (Character.isLowerCase (character) || Character.isDigit (character)) {
		
        typeCharacter (Character.toUpperCase(character));
			
    
		}
	}


}