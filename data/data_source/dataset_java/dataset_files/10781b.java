public class GPTCloneBench  {

 public static Boolean isAnagram (String word, String anagram_word)  {
	
    if (word.length() != anagram_word.length())  {
		
        return false;
			
    
		}
    int[] word_count = new int[26];
		
    int[] anagram_count = new int[26];
		
    for (char c : word.toLowerCase().toCharArray())  {
		
        int index = c - 'a';
			
        word_count[index]++;
			
    
		}
    for (char c : anagram_word.toLowerCase().toCharArray())  {
		
        int index = c - 'a';
			
        anagram_count[index]++;
			
    
		}
    for (int i = 0 ;
		 i < 26 ;
		 i++)  {
		
        if (word_count[i] != anagram_count[i])  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}