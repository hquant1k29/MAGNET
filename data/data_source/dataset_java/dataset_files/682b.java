public class GPTCloneBench  {

public static String shuffle (String text)  {
	
    char [] characters = text.toCharArray ();
		
    for (int i = 0;
		
    i < characters.length;
		 i ++)  {
		
        int randomIndex = (int) (Math.random () * characters.length);
			
        char temp = characters [randomIndex];
			
        characters [randomIndex] = characters [i];
			
        characters [i] = temp;
			
    
		}
    return new String (characters);
		

	}


}