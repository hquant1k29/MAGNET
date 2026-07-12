public class GPTCloneBench  {

 boolean isPalindrome(String s)  {
	
    if(s == null)
        return false;
		
    return IntStream.range(0, s.length() / 2)
        .noneMatch(p -> s.charAt(p) != s.charAt(s.length() - p - 1));
		

	}


}