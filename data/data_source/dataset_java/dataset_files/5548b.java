public class GPTCloneBench  {

private void type (char character)  {
	
    handleSpecialCharacter (character);
		
    if (Character.isDigit (character))  {
		
        typeCharacter (character);
			
    
		}
    else  {
		
        if (Character.isLowerCase (character))  {
			
            typeCharacter (Character.toUpperCase (character));
				
        
			}
        else if (Character.isUpperCase (character))  {
			
            typeShiftCharacter (character);
				
        
			}
    
		}

	}


}