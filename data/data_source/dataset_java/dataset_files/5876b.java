public class GPTCloneBench  {

public static boolean isBalanced_v4 (String str)  {
	
    boolean result = false;
		
    if (str.length () < 2) return false;
		
    Stack < Character > stack = new Stack < > ();
		
    int length = str.length();
		
    for (int i = 0;
		 i < length;
		 i ++)  {
		
        char ch = str.charAt (i);
			
        if (! parenthesesMapRight.containsKey (ch) && ! parenthesesMapLeft.containsKey (ch))  {
			
            continue;
				
        
			}
        if (parenthesesMapLeft.containsKey (ch))  {
			
            stack.push (ch);
				
        
			} else  {
			
            if (stack.size() > 0 && stack.peek() == parenthesesMapRight.get (ch).charValue ())  {
				
                stack.pop();
					
                result = true;
					
            
				} else  {
				
                return false;
					
            
				}
        
			}
    
		}
    if (stack.size() > 0) return result = false;
		
    return result;
		

	}


}