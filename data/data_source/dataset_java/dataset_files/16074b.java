public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    return Arrays.equals(s1.chars().sorted().toArray(), s2.chars().sorted().toArray());
		

	}


}