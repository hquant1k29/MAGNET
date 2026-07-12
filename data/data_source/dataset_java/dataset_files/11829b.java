public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    int n = str.length()-1;
		
    int i = 0;
		
    while (n > i)  {
		
        if (str.charAt(i++) != str.charAt(n--)) return false;
			
    
		}
    return true;
		

	}


}