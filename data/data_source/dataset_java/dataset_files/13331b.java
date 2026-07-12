public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    int[] arr = new int[26];
		
    s1.chars().forEach(c -> arr[c - 'a']++);
		
    s2.chars().forEach(c -> arr[c - 'a']--);
		
    return IntStream.of(arr).allMatch(i -> i == 0);
		

	}


}