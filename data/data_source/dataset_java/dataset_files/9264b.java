public class GPTCloneBench  {

private void type(char character)  {
	
    handleSpecialCharacter(character);
		    if (Character.isLetter(character)) {
		
        typeCharacter(Character.toUpperCase(character));
			
    
		} else if (Character.isDigit(character))  {
		
        typeCharacter(character);
			
    
		}

	}


}