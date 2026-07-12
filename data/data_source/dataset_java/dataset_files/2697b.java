public class GPTCloneBench  {

public static String shuffleType3 (String inputText)  {
	
    char [] characters = inputText.toCharArray ();
		
    for (int i = 0;
		
    i < characters.length;
		 i ++)  {
		
        int randomNumber = (int) (Math.random () * characters.length);
			
        char tempCharacter = characters [i];
			
        characters [i] = characters [randomNumber];
			
        characters [randomNumber] = tempCharacter;
			
    
		}
    return new String (characters);
		

	}


}