public class GPTCloneBench  {

    
public static String shuffle(String text)  {
	
    char[] characters = text.toCharArray();
		
    Random rnd = new Random();
		
    for (int i = characters.length - 1;
		 i > 0;
		 i--)  {
		
        int index = rnd.nextInt(i + 1);
			
        char a = characters[index];
			
        characters[index] = characters[i];
			
        characters[i] = a;
			
    
		}
    return new String(characters);
		

	}


}