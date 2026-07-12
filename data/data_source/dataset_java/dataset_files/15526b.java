public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    return new HashSet<>(Arrays.asList(s1.split(""))).equals(new HashSet<>(Arrays.asList(s2.split(""))));
		

	}


}