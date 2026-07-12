public class GPTCloneBench  {

 boolean isPalindrome(String s)  {
	
    return s.equals(new StringBuilder(s).reverse().toString());
		

	}


}