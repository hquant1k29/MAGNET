public class GPTCloneBench  {

public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    char [] strChars = str.toCharArray ();
		
    List < Character > word = new ArrayList < > ();
		
    for (char c : strChars)  {
		
        word.add (c);
			
    
		}
    for (int i = 0;
		 i < word.size ();
		 i++) {
		
        if ((word.size () == 1) || (word.size () == 0))  {
			
            return true;
				
        
			}
        if (word.get (i) == word.get (word.size () - i - 1))  {
			
            word.remove (i);
				
            word.remove (word.size () - i - 1);
				
        
			} else  {
			
            return false;
				
        
			}
    
		}

	}


}