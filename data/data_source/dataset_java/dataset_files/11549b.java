public class GPTCloneBench  {

 public static Boolean isAnagram (String word, String anagram_word)  {
	
    if (word.length() != anagram_word.length())  {
		
        return false;
			
    
		}
    List<Character> word_list = new ArrayList<>();
		
    List<Character> anagram_word_list = new ArrayList<>();
		
    for (char c : word.toCharArray())  {
		
        word_list.add(c);
			
    
		}
    for (char c : anagram_word.toCharArray())  {
		
        anagram_word_list.add(c);
			
    
		}
    Collections.sort(word_list);
		
    Collections.sort(anagram_word_list);
		
    return word_list.equals(anagram_word_list);
		

	}


}