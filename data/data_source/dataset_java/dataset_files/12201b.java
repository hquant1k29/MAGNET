public class GPTCloneBench  {

static String shuffle (String text)  {
	
    char[] characters = text.toCharArray();
		
    Random rand = ThreadLocalRandom.current();
		
    for (int i = characters.length - 1;
		 i > 0;
		 i--)  {
		
        int index = rand.nextInt(i + 1);
			
        char tmp = characters[index];
			
        characters[index] = characters[i];
			
        characters[i] = tmp;
			
    
		}
    return new String(characters);
		

	}


}