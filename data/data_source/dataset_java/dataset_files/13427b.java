public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    for (int i = 0, j = str.length() - 1;
		 i < j;
		 i++, j--)  {
		
        if (str.charAt(i) != str.charAt(j)) return false;
			
    
		}
    return true;
		

	}


}