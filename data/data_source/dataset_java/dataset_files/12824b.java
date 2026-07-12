public class GPTCloneBench  {

public static boolean isAnagram(String word, String anagram) {
	        
    if(word.length() != anagram.length()) {
		
        return false;
			
    
		}
    char[] chars = word.toLowerCase().toCharArray();
		
    for(char c : chars) {
		
        int index = anagram.toLowerCase().indexOf(c);
			
        if(index != -1) {
			
            anagram = anagram.substring(0,index) + anagram.substring(index +1, anagram.length());
				
        
			} else  {
			
            return false;
				
        
			}
    
		}
    return anagram.isEmpty();
		

	}


}