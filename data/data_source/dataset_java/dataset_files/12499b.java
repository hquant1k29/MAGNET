public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
    char[] ArrayS1 = s1.toLowerCase().toCharArray();
		
    char[] ArrayS2 = s2.toLowerCase().toCharArray();
		
    Arrays.sort(ArrayS1);
		
    Arrays.sort(ArrayS2);
		
    return Arrays.equals(ArrayS1, ArrayS2) ? true : false;
		

	}


}