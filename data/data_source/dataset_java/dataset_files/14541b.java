public class GPTCloneBench  {

// Implementation 2
public static boolean isAnagram2(String first, String second)  {
	
    char[] firstChars = first.toCharArray();
		
    char[] secondChars = second.toCharArray();
		
    Arrays.sort(firstChars);
		
    Arrays.sort(secondChars);
		
    return Arrays.equals(firstChars, secondChars);
		

	}


}