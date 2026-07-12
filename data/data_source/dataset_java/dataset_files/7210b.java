public class GPTCloneBench  {

 private void type (char character)  {
	
    if (specialCharExists (character))  {
		
        specialCharacterHandler(character);
			
    
		} 
    else if (isLowerCase (character))  {
		
        typeCharacter (Character.toUpperCase (character));
			
    
		}
    else if (isUpperCase (character))  {
		
        typeShiftCharacter (character);
			
    
		}
    else if (isDigit (character))  {
		
        typeCharacter (character);
			
    
		}

	}


}