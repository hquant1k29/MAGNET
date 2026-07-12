public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
	if (s1.length() != s2.length()) {
		
		return false;
			
	
		}
	s1 = s1.toLowerCase();
		
	s2 = s2.toLowerCase();
		
	int[] counter = new int[26];
		
	for (int i = 0;
		 i < s1.length();
		 i++) {
		
		counter[s1.charAt(i)-'a']++;
			
		counter[s2.charAt(i)-'a']--;
			
	
		}
	for (int count : counter) {
		
		if(count != 0) {
			
			return false;
				
		
			}
	
		}
	return true;
		

	}


}