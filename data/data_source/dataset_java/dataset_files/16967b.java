public class GPTCloneBench  {

public static boolean isPermutation (String str1, String str2)  {
	
    return (str1.chars().sorted().toArray() == str2.chars().sorted().toArray());
		

	}


}