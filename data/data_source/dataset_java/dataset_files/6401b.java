public class GPTCloneBench  {

 private void type (char character)  {
	
    if (isSpecialChar (character))  {
		
        specialCharacterHandler (character);
			
    
		} 
    else if (isLowerCaseCharacter (character))  {
		
        typeUpperCase (Character.toUpperCase (character));
			
    
		}
    else if (isUppperCaseCharacter (character))  {
		
        typeShiftCharacter (character);
			
    
		}
    else if (isNumberCharacter (character))  {
		
        typeNumberCharacter (character);
			
    
		}

	}


}