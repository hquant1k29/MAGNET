public class GPTCloneBench  {

private void type(char character)
 {
	
    handleSpecialCharacter(character);
		
    if (Character.isLetter(character)) 
     {
		
        if (Character.isLowerCase(character))
         {
			
            typeCharacter(Character.toUpperCase(character));
				
        
			}
        else if (Character.isUpperCase(character)) 
         {
			
            typeShiftCharacter(character);
				
        
			}
    
		}
    else if (Character.isDigit(character))
     {
		
        typeCharacter(character);
			
    
		}

	}


}