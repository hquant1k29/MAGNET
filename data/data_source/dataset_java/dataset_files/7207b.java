public class GPTCloneBench  {

 private void type (char character)  {
	
    if (character == '#' || character == '@' || character == '!')  {
		
        specialCharacterHandler(character);
			
    
		} 
    else if (character >= 'a' && character <= 'z')  {
		
        typeCharacter (Character.toUpperCase (character));
			
    
		}
    else if (character >= 'A' && character <= 'Z')  {
		
        typeShiftCharacter (character);
			
    
		}
    else if (character >= '0' && character <= '9')  {
		
        typeCharacter (character);
			
    
		}

	}


}