public class GPTCloneBench  {

private void type(char character)  {
	
    handleSpecialCharacter(character);
		
    if (StringUtils.isAllLowerCase(String.valueOf(character)))  {
		
        typeCharacter(Character.toUpperCase(character));
			
    
		} else if (StringUtils.isAllUpperCase(String.valueOf(character)))  {
		
        typeShiftCharacter(character);
			
    
		} else if (StringUtils.isNumeric(String.valueOf(character)))  {
		
        typeCharacter(character);
			
    
		}

	}


}