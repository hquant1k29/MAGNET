public class GPTCloneBench  {

 public static boolean isAnagram(String word, String anagram_word)  {
	
    char[] charFromWord = word.toCharArray();
		
    char[] charFromAnagram = anagram_word.toCharArray();
		
    Arrays.sort(charFromWord);
		
    Arrays.sort(charFromAnagram);
		
    return Arrays.equals(charFromWord, charFromAnagram);
		

	}


}