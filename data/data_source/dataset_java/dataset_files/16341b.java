public class GPTCloneBench  {

 boolean isPalindrome(String s)  {
	
    return IntStream.range(0, s.length() / 2)
        .allMatch(i -> s.charAt(i) == s.charAt(s.length() - i - 1));
		

	}


}