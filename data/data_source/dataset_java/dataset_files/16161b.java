public class GPTCloneBench  {

 public static Boolean isAnagram (String word, String anagram_word)  {
	
    if (word.length() != anagram_word.length())  {
		
        return false;
			
    
		}
    HashMap<Character, Integer> word_map = new HashMap<>();
		
    for (char c : word.toCharArray())  {
		
        word_map.put(c, word_map.getOrDefault(c, 0) + 1);
			
    
		}
    for (char c : anagram_word.toCharArray())  {
		
        if (!word_map.containsKey(c))  {
			
            return false;
				
        
			}
        word_map.put(c, word_map.get(c) - 1);
			
    
		}
    for (char c : word_map.keySet())  {
		
        if (word_map.get(c) != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}