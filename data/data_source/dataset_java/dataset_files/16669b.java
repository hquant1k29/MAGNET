public class GPTCloneBench  {

public static boolean isAnagram (String s1, String s2)  {
	
    return new StringBuilder(s1).reverse().toString()
    .equalsIgnoreCase(new StringBuilder(s2).reverse().toString());
		

	}


}