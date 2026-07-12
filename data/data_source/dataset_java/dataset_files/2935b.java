public class GPTCloneBench  {

public static String shuffle (String text)  {
	
    char [] characters = text.toCharArray ();
		
    for (int i = 0;
		
    i < characters.length;
		 i ++)  {
		
        int randomIndex = (int) (Math.random () * characters.length);
			
        char tmp = characters [i];
			
        characters [i] = characters [randomIndex];
			
        characters [randomIndex] = tmp;
			
    
		}    return new String (characters);
		

	}


}