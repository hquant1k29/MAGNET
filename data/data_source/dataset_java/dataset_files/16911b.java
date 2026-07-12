public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
	if(s1.length() != s2.length()) {
		
		return false;
			
	
		}
	List<Character> list1 = s1.toLowerCase().chars().mapToObj(c -> (char) c).collect(Collectors.toList());
		
	Collections.sort(list1);
		
	List<Character> list2 = s2.toLowerCase().chars().mapToObj(c -> (char) c).collect(Collectors.toList());
		
	Collections.sort(list2);
		
	return list1.equals(list2);
		

	}


}