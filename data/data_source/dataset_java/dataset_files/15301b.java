public class GPTCloneBench  {

static String shuffle (String text)  {
	
    char[] chars = text.toCharArray();
		
    for (int i = 0;
		 i < chars.length;
		 i++)  {
		
        int randomIndex = (int)(Math.random() * chars.length);
			
        char temp = chars[i];
			
        chars[i] = chars[randomIndex];
			
        chars[randomIndex] = temp;
			
    
		}
    return new String(chars);
		

	}


}