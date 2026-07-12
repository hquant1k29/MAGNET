public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    int n = str.length();
		
    if (n <= 1)
        return true;
		
    for (int i = 0;
		 i <= n / 2;
		 i++) 
        if (str.charAt(i) != str.charAt(n - i - 1)) 
            return false;
		
    return true;
		

	}


}