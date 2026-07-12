public class GPTCloneBench  {

 public static Boolean isAnagram(String word, String anagram_word)  {
	
    if (word.length() != anagram_word.length())  {
		
        return false;
			
    
		}
    Map<Character, Integer> word_map = new HashMap<>();
		
    Map<Character, Integer> anagram_words_map = new HashMap<>();
		
    for (char c : word.toCharArray())  {
		
        word_map.put(c, word_map.getOrDefault(c, 0) + 1);
			
    
		}
    for (char c : anagram_word.toCharArray())  {
		
        anagram_words_map.put(c, anagram_words_map.getOrDefault(c, 0) + 1);
			
    
		}
    for (char c : word_map.keySet())  {
		
        if (!anagram_words_map.containsKey(c) || anagram_words_map.get(c) != word_map.get(c))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}