public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input) {
	
    char[] ch = input.toCharArray();
		
    
    int i = 1, j = 1;
		
    while( i < ch.length) {
		
        if(ch[i] != ch[i - 1])
            ch[j++] = ch[i];
			
        i++;
			
    
		}    return new String(ch).substring(0, j);
		

	}


}