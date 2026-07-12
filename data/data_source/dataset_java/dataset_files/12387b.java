public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    return IntStream.range(0, str.length() / 2)
        .noneMatch(p -> str.charAt(p) != str.charAt(str.length() - p - 1));
		

	}


}