public class GPTCloneBench  {

 public static String shuffle(String text) {
	
    int len = text.length();
		
    char[] characters = new char[len];
		
    for(int i=0;
		 i<len;
		 i++) {
		
        int r = (int)(Math.random()*len);
			
        if(characters[r]==0) {
			
            characters[r] = text.charAt(i);
				
        
			}
        else {
			
            i--;
				
        
			}
    
		}
    return new String(characters);
		

	}


}