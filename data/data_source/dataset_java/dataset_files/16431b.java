public class GPTCloneBench  {

 
public static boolean isAnagram(String s1, String s2)  {
	
    return s1.chars().mapToObj(c -> (char)c).sorted().collect(Collectors.toList())
        .equals(s2.chars().mapToObj(c -> (char)c).sorted().collect(Collectors.toList()));
		

	}


}