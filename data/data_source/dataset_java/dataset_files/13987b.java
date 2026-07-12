public class GPTCloneBench  {

private void type(char character)  {
	
    handleSpecialCharacter(character);
		
    switch(Character.getType(character))  {
		
        case Character.LOWERCASE_LETTER:
            typeCharacter(Character.toUpperCase(character));
			
            break;
			
        case Character.UPPERCASE_LETTER:
            typeShiftCharacter(character);
			
            break;
			
        case Character.DECIMAL_DIGIT_NUMBER:
            typeCharacter(character);
			
            break;
			
    
		}        

	}


}