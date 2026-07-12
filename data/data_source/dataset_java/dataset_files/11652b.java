public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    int n = Math.min(s1.length(), s2.length());
		
    int[] letters = new int[26];
		 
    for (int i = 0;
		 i < n;
		 i++)  {
		
        letters[s1.charAt(i) - 'a']++;
			
        letters[s2.charAt(i) - 'a']--;
			
    
		}
    return Arrays.stream(letters).allMatch(i -> i == 0);
		

	}


}