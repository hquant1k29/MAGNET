public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    char[] str1 = s1.replaceAll("[\\W]", "").toLowerCase().toCharArray();
		
    char[] str2 = s2.replaceAll("[\\W]", "").toLowerCase().toCharArray();
		
    Arrays.sort(str1);
		
    Arrays.sort(str2);
		
    return Arrays.equals(str1, str2);
		

	}


}