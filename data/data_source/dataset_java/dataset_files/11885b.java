public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    int left = 0;
		
    int right = str.length() - 1;
		
    while (right > left)  {
		
        if (str.charAt(left++) != str.charAt(right--)) return false;
			
    
		}
    return true;
		

	}


}