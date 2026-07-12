public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    return IntStream.range(0, str.length() / 2)
        .allMatch(i -> str.charAt(i) == str.charAt(str.length() - i - 1));
		

	}


}