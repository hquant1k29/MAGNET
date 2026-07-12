public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    if(s1.length()!=s2.length()) return false;
		
    return s1.chars().sorted().boxed().collect(Collectors.toList())
        .equals(s2.chars().sorted().boxed().collect(Collectors.toList()));
		

	}


}