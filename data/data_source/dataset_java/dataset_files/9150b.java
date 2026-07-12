public class GPTCloneBench  {

 public static String shuffle (String text) 
 {
	 
    char [] characters = text.toCharArray();
		 
    Random r = new Random();
		 
    for (int i = characters.length-1;
		 i > 0;
		 i--) 
     {
		 
        int j = r.nextInt(i+1);
			 
        char temp = characters[i];
			 
        characters[i] = characters[j];
			 
        characters[j] = temp;
			 
    
		} 
    return new String(characters);
		 

	} 


}