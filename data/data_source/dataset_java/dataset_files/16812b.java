public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    char [] strChars = str.toCharArray ();
		    int j = strChars.length-1;
		
    for (int i = 0;
		 i < strChars.length / 2;
		i ++)  {
		
        if (strChars[i] != strChars[j--])  {
			
            return false;
				
        
			}
    
		}
    return true;
		       

	}


}