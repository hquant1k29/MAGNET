public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    return str.equals(new StringBuilder(str).reverse().toString());
		

	}


}