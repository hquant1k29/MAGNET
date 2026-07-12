public class GPTCloneBench  {

 private void type (char character)  {
	
    if(Character.isUpperCase(character))  {
		
        typeShiftCharacter(character);
			
    
		} else  {
		
        switch(character)  {
			
            case '@':
            case '#':
            case '$':
            case '!':
                handleSpecialCharacter(character);
				
                break;
				
            default:
                if(Character.isLowerCase(character))  {
				
                    typeCharacter(Character.toUpperCase(character));
					
                
				} else if(Character.isDigit(character))  {
				
                    typeCharacter(character);
					
                
				}
        
			}
    
		}

	}


}