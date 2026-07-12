public class GPTCloneBench  {

 
public static boolean isAnagram(String s1, String s2)  {
	
    return s1.replaceAll(" ","").length() == s2.replaceAll(" ","").length() && 
    s1.replaceAll(" ","").toLowerCase().chars()
    .filter(c -> "abcdefghijklmnopqrstuvwxyz".indexOf(c) >= 0)
    .sorted()
    .equals(s2.replaceAll(" ","").toLowerCase().chars()
    .filter(c -> "abcdefghijklmnopqrstuvwxyz".indexOf(c) >= 0)
    .sorted());
		

	}


}