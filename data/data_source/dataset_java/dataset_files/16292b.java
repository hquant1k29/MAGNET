public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    String reversed = IntStream.rangeClosed(1, str.length())
        .mapToObj(i -> str.charAt(str.length() - i))
        .map(String::valueOf)
        .collect(Collectors.joining());
		
    return str.equals(reversed);
		

	}


}