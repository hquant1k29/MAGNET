public class GPTCloneBench  {

private void type(char character)  {
	
    Action action = handleSpecialCharacter(character);
		
    switch(action)  {
		
        case UPPER: typeCharacter(Character.toUpperCase(character));
			 break;
			
        case SHIFT: typeShiftCharacter(character);
			 break;
			
        case DIGIT: typeCharacter(character);
			 break;
			
    
		}

	}


}