public class GPTCloneBench  {

public static boolean isPalindrome(String str)  {
	
    str = str.toUpperCase();
		
    String reverse = new StringBuffer(str).reverse().toString();
		
    return str.equals(reverse);
		

	}


}