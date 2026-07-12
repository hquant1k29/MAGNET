public class GPTCloneBench  {

public static boolean isBalanced (String str)  {
	
    if (str.length () < 2) return false;
		
    Stack < Character > stack = new Stack < > ();
		
    for (int i = 0;
		
    i < str.length ();
		 i ++)  {
		
        char ch = str.charAt (i);
			
        if (! parenthesesMapLeft.containsKey (ch) && ! parenthesesMapRight.containsKey (ch))  {
			
            continue;
				
        
			}
        if (parenthesesMapLeft.containsKey (ch))  {
			
            stack.push (ch);
				
        
			} else  {
			
            if (stack.isEmpty ()) return false;
				
            if (stack.pop () != parenthesesMapRight.get (ch).charValue ())  {
				
                return false;
					
            
				}
        
			}
    
		}
    return stack.isEmpty ();
		

	}


}