public class GPTCloneBench  {

public static String shuffle (String text)  {
	
    char [] characters = text.toCharArray ();
		
    for (int i = characters.length - 1;
		
    i >=0;
		 i --)  {
		
        int randomIndex = (int) (Math.random () * characters.length);
			
        char temp = characters [i];
			
        characters [i] = characters [randomIndex];
			
        characters [randomIndex] = temp;
			
    
		}
    return new String (characters);
		

	}


}