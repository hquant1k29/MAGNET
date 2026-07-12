public class GPTCloneBench  {

 public static Boolean isAnagram(String word, String anagram_word)  {
	
    if (word.length() != anagram_word.length())  {
		
        return false;
			
    
		}
    int[] word_count = new int[256];
		
    int[] anagram_words_count = new int[256];
		
    for (char c : word.toCharArray())  {
		
        word_count[c]++;
			
    
		}
    for (char c : anagram_word.toCharArray())  {
		
        anagram_words_count[c]++;
			
    
		}
    for (int i = 0;
		 i < 256;
		 i++)  {
		
        if (word_count[i] != anagram_words_count[i])  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}