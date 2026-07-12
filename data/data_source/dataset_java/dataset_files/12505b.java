public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    return new StringBuilder(str).reverse().toString().equals(str);
		

	}


}