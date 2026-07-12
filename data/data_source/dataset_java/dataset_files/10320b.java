public class GPTCloneBench  {

public static boolean isPermutation (String str1, String str2)  {
	
    return str1.length() == str2.length() && str1.chars().sum() == str2.chars().sum();
		

	}


}