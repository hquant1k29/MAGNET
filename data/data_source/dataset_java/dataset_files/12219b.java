public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    return s1.chars().sum() == s2.chars().sum();
		

	}


}