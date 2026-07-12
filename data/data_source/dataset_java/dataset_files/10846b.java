public class GPTCloneBench  {

public static boolean isAnagram(String word, String anagram)  {
	
    if (word.length() != anagram.length())  {
		
        return false;
			
    
		} else  {
		
        char[] wordArray = word.toLowerCase().toCharArray();
			
        char[] anagramArray = anagram.toLowerCase().toCharArray();
			
        for (int i = 0;
			 i<wordArray.length;
			 i++)  {
			
            int index = new String(anagramArray).indexOf(wordArray[i]);
				
            if (index != -1)  {
				
                anagramArray = (new String(anagramArray).substring(0, index) + new String(anagramArray).substring(index + 1)).toCharArray();
					
            
				} else  {
				
               return false;
					
            
				}
        
			}
        return true;
			
    
		}

	}


}