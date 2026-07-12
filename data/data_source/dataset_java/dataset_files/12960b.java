public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    StringBuilder string;
		
    string = new StringBuilder(str);
		
    string.reverse();
		
    if(str.equals(string.toString()))
        return true;
		
    else 
        return false;
		

	}


}