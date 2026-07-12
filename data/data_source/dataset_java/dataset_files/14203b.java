public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    char[] letters = str.toCharArray();
		
    for (int i = 0;
		 i < letters.length / 2;
		 i++)  {
		
        if (letters[i] != letters[letters.length - 1 - i])  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}