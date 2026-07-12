public class GPTCloneBench  {

 private void type (char character)  {
	
    if (character == '#' || character == '@' || character == '!')  {
		
        specialCharacterHandler(character);
			
    
		} 
    else if (Character.isLowerCase (character))  {
		
        typeCharacter (Character.toUpperCase (character));
			
    
		}
    else if (Character.isUpperCase (character))  {
		
        typeShiftCharacter (character);
			
    
		}
    else if (Character.isDigit (character))  {
		
        typeCharacter (character);
			
    
		}

	}


}