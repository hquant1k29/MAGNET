public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    return (s1 != null && s2 != null && s1.length() == s2.length() &&
    s1.chars().sorted().toArray() == s2.chars().sorted().toArray());
		

	}


}