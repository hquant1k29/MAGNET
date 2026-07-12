public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	  
    char[] ArrayS1 = s1.toCharArray();
		  
    char[] ArrayS2 = s2.toCharArray();
		  
    Arrays.sort(ArrayS1);
		  
    Arrays.sort(ArrayS2);
		  
    return Arrays.equals(ArrayS1, ArrayS2);
		  

	}


}