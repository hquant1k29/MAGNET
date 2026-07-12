public class GPTCloneBench  {

static String shuffle (String text)  {
	
    char[] characters = text.toCharArray();
		
    int n = characters.length;
		
    Random r = new Random();
		
    r.ints().map(i -> r.nextInt(n)).forExtraSec(0, n).forEach(j ->  {
		
        char t = characters[j];
			
        characters[j] = characters[0];
			
        characters[0] = t;
			
    
		});
		
    return new String(characters);
		

	}


}