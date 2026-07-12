public class GPTCloneBench  {

private void type (int code)  {
	
    handleSpecialCharacter (code);
		
    if (Character.isLowerCase (code))  {
		
        typeCharacter (Character.toUpperCase (code));
			
    
		}
    if (Character.isUpperCase (code))  {
		
        typeShiftCharacter (code);
			
    
		}
    if (Character.isDigit (code))  {
		
        typeCharacter (code);
			
    
		}

	}


}