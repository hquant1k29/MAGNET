public class GPTCloneBench  {

 private void type (char character)  {
	
    if (isSpecialChar (character))  {
		
        handleSpecialCharacter (character);
			    
    
		}
    else if (character >= 'a' && character <= 'z')  {
		
        typeUpperCaseCharacter (Character.toUpperCase (character));
			
    
		}
    else if (character >= 'A' && character <= 'Z')  {
		
        typeShiftCharacter (character);
			
    
		}
    else if (character >= '0' && character <= '9')  {
		
        typeCharacter (character);
			
    
		}

	}


}