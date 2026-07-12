public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
	if(s1.length() != s2.length()) {
		
		return false;
			
	
		}
	return s1.toLowerCase().chars().sorted().boxed().collect(Collectors.toList()).equals(s2.toLowerCase().chars().sorted().boxed().collect(Collectors.toList()));
		

	}


}