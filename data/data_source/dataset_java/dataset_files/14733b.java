public class GPTCloneBench  {

public static boolean isPermutation (String str1, String str2)  {
	
    return str1.chars().boxed().sorted().collect(Collectors.toList())
        .equals(str2.chars().boxed().sorted().collect(Collectors.toList()));
		

	}


}