public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    String reversed = new StringBuffer().append(str).reverse().toString();
		
    return str.equals(reversed);
		

	}


}