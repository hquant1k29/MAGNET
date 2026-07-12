public class GPTCloneBench  {

 private void type (char character) {
	
    char uppercase = Character.toUpperCase(character);
		
    char[] specialChars =  {
		'@','#','$','!'
		};    for(char special : specialChars) {
		
            if(character == special) {
			
                handleSpecialCharacter(character);
				
                return;
				
            
			}
    
		}
    if(uppercase == character) {
		
        typeShiftCharacter(character);
			
    
		}
    else if(Character.isLowerCase(character)) {
		
        typeCharacter(uppercase);
			
    
		}
    else if(Character.isDigit(character)) {
		
        typeCharacter(character);
			
    
		}

	}


}