public class GPTCloneBench  {

public static boolean areAnagrams (String one, String two)  {
	
    char[] str1 = one.toLowerCase ().toCharArray ();
		
    char[] str2 = two.toLowerCase ().toCharArray ();
		
    Arrays.sort(str1);
		
    Arrays.sort(str2);
		
    return Arrays.equals(str1, str2);
		

	}


}