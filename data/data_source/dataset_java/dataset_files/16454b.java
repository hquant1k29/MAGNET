public class GPTCloneBench  {

public static String shuffle(String text)  {
	
    char[] characters = text.toCharArray();
		
    int length = characters.length;
		
    for (int i = length;
		 i > 0;
		 i--)  {
		
        int rand = (int) (Math.random() * i);
			
        char c = characters[rand];
			
        characters[rand] = characters[i - 1];
			
        characters[i - 1] = c;
			
    
		}
    return new String(characters);
		

	}


}