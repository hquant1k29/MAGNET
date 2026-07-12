public class GPTCloneBench  {

 private void type (char character)  {
	 
   if (character >= 'A' && character <= 'Z')  {
		 
       typeShiftCharacter(character);
			 
   
		}
   else if (Character.isLowerCase (character) || character == '@' || character == '#' || character == '$' || character == '!')  {
		
       handleSpecialCharacter(character);
			 
   
		} 
   else if (character >= 'a' && character <= 'z')  {
		 
       typeCharacter (Character.toUpperCase(character));
			 
   
		} 
   else if (character >= '0' && character <= '9')  {
		 
       typeCharacter (character);
			 
   
		} 

	}


}