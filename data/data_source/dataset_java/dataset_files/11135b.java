public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    Map<Character, Integer> map1 = s1.chars().boxed().collect(Collectors.toMap(
         k -> Character.valueOf((char) k.intValue()),
         v -> 1,
         Integer::sum));
		
    Map<Character, Integer> map2 = s2.chars().boxed().collect(Collectors.toMap(
         k -> Character.valueOf((char) k.intValue()),
         v -> 1,
         Integer::sum));
		
    return map1.equals(map2);
		

	}


}