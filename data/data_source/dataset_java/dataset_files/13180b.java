public class GPTCloneBench  {

static String shuffle (String text)  {
	
    char[] elements = text.toCharArray();
		
    for (int i = 0;
		 i < elements.length;
		 i++) {
		
        int randomIndex = (int)(Math.random() * elements.length);
			
        char temp = elements[i];
			
        elements[i] = elements[randomIndex];
			
        elements[randomIndex] = temp;
			
    
		}
    return new String(elements);
		

	}


}