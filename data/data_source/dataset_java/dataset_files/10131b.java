public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    int[] arr = new int[26];
		
    for (int i = 0;
		 i < s1.length();
		 i++)  {
		
        arr[s1.charAt(i) - 'a']++;
			
        arr[s2.charAt(i) - 'a']--;
			
    
		}    return Arrays.stream(arr).noneMatch(i -> i != 0);
		

	}


}