public class GPTCloneBench  {

 private void type (char character)  {
	
    if (isSpecialChar (character))  {
		
        handleSpecialChar (character);
			
    
		} 
    else if (isAlphaChar (character))  {
		
        typeUpperCase (Character.toUpperCase (character));
			
    
		}
    else if (Character.isUpperCase (character))  {
		
        typeCapitalCharacter (character);
			
    
		}
    else if (Character.isDigit (character))  {
		
        typeDigitCharacter (character);
			
    
		}

	}


}