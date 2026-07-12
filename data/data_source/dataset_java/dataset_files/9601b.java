public class GPTCloneBench  {

private void type (char character)  {
	
    handleSpecialCharacter (character);
		
    switch(character) {
		
        case Character.isLowerCase (character):
            typeCharacter (Character.toUpperCase (character));
			
            break;
			
        case Character.isUpperCase (character):
            typeShiftCharacter (character);
			
            break;
			
        case Character.isDigit (character):
            typeCharacter (character);
			
            break;
			
        default:
            break;
			
    
		}
	}


}