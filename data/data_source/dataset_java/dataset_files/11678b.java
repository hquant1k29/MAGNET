public class GPTCloneBench  {

 public static boolean isAnagram(String word, String anagram) {
	
    String temp1 = word.replaceAll(" ", "").toLowerCase();
		
    String temp2 = anagram.replaceAll(" ", "").toLowerCase();
		
    if(temp1.length() != temp2.length()) {
		
        return false;
			
    
		} else  {
		
        for(int i = 0;
			 i < temp1.length();
			 i++) {
			
            temp2 = temp2.replaceFirst("" + temp1.charAt(i), "");
				
        
			}
        if(temp2.isEmpty()) {
			
            return true;
				
        
			} else  {
			
            return false;
				
        
			}
    
		}

	}


}