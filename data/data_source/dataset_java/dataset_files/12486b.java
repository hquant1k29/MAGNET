public class GPTCloneBench  {

public static boolean isAnagram(String word, String anagram)  {
	
    char[] charFromWord = word.toLowerCase().toCharArray();
		
    char[] charFromAnagram = anagram.toLowerCase().toCharArray();
		
    java.util.Arrays.sort(charFromWord);
		
    java.util.Arrays.sort(charFromAnagram);
		
    return java.util.Arrays.equals(charFromWord, charFromAnagram);
		

	}


}