public class GPTCloneBench  {

 public static Boolean isAnagram(String word, String anagram_word)  {
	
    if (word.length() != anagram_word.length())  {
		
        return false;
			
    
		}
    int[] word_count = new int[127];
		
    int[] anagram_count = new int[127];
		
    for (char c : word.toCharArray())  {
		
        word_count[(int)c]++;
			
    
		}
    for (char c : anagram_word.toCharArray())  {
		
        anagram_count[(int)c]++;
			
    
		}
    for (int i = 0;
		 i < 127;
		 i++)  {
		
        if (word_count[i] != anagram_count[i])  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}