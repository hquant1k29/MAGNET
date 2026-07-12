public class GPTCloneBench  {

public static boolean isPalindrome1 (String str)  {
	
    str = str.toUpperCase ();
		
    char [] strChars = str.toCharArray ();
		
    Stack < Character > word = new Stack < > ();
		
    for (char c : strChars)  {
		
        word.push (c);
			
    
		}
    while (true)  {
		
        if ((word.size () == 1) || (word.size () == 0))  {
			
            return true;
				
        
			}
        if (word.peek () == word.get (0))  {
			
            word.pop ();
				
            word.remove (0);
				
        
			} else  {
			
            return false;
				
        
			}
    
		}

	}


}