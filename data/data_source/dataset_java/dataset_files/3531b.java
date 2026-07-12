public class GPTCloneBench  {

public static String shuffle (String text)  {
	
    char [] characters = text.toCharArray ();
		
    for (int i = 0;
		
    i < characters.length;
		 i ++)  {
		
        int randomPos = (int) (Math.random () * characters.length);
			
        char tempVar = characters [i];
			
        characters [i] = characters [randomPos];
			
        characters [randomPos] = tempVar;
			
    
		}    return new String (characters);
		

	}


}