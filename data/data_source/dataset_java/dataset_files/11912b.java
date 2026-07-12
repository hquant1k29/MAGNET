public class GPTCloneBench  {

public static boolean isPermutation(String str1, String str2)  {
	
    return Arrays.equals(getLetterCounts(str1), getLetterCounts(str2));
		

	}


}