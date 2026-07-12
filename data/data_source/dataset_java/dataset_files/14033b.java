public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    StringBuilder sb = new StringBuilder(str);
		
    String reverse = sb.reverse().toString();
		
    return str.equals(reverse);
		

	}


}