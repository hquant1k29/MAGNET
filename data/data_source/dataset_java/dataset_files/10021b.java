public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    char [] strChars = str.toCharArray ();
		
    for (int i = 0;
		 i < strChars.length / 2;
		 i++)  {
		
        if (strChars[i] != strChars[strChars.length - i - 1])  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}