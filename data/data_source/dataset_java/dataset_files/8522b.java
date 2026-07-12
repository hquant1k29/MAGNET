public class GPTCloneBench  {

private void type(char character)  {
	
    if (!handleSpecialCharacter(character) && Character.isDigit(character))  {
		
        typeCharacter(character);
			
        return;
			
    
		}
    if (Character.isLowerCase(character))  {
		
        typeCharacter(Character.toUpperCase(character));
			
    
		} else if(Character.isUpperCase(character))  {
		
        typeShiftCharacter(character);
			
    
		}

	}


}