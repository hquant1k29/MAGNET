public class GPTCloneBench  {

static String shuffle(String text)  {
	
    char[] textArray = text.toCharArray();
		
    Random rnd = new Random();
		
    for (int i = textArray.length - 1;
		 i > 0;
		 i--)  {
		
        int index = rnd.nextInt(i + 1);
			
        char a = textArray[index];
			
        textArray[index] = textArray[i];
			
        textArray[i] = a;
			
    
		}
    return new String(textArray);
		

	}


}