public class GPTCloneBench  {

public static boolean isPermutation (String str1, String str2)  {
	
    return str1.chars().distinct().count() == str2.chars().distinct().count();
		

	}


}