public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    return IntStream.range(0, s1.length())
        .allMatch(i -> s1.chars().filter(c -> c == s1.charAt(i)).count() ==
                      s2.chars().filter(c -> c == s1.charAt(i)).count());
		

	}


}