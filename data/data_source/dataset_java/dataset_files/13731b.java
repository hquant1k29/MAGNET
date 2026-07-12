public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2) {
	
    if (s1.length() != s2.length()) return false;
		
    List<String> list1 = Arrays.stream(s1.split("")).sorted().collect(Collectors.toList());
		
    List<String> list2 = Arrays.stream(s2.split("")).sorted().collect(Collectors.toList());
		
    return list1.equals(list2);
		

	}


}