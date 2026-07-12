public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
    char[] charArr1 = s1.toCharArray();
		
    char[] charArr2 = s2.toCharArray();
		
    Arrays.sort(charArr1);
		
    Arrays.sort(charArr2);
		
    return Arrays.equals(charArr1, charArr2);
		

	}


}