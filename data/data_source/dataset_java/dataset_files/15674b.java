public class GPTCloneBench  {

public static boolean isPermutation(String str1, String str2)  {
	
    return new HashSet<>(Arrays.asList(str1.split(""))).equals(new HashSet<>(Arrays.asList(str2.split(""))));
		

	}


}