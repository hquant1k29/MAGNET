public class GPTCloneBench  {

 public static boolean isBalanced (String str)  {
	boolean result = false;
		
    if (str.length () < 2) return false;
		
    Stack < Character > stack = new Stack < > ();
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        char ch = str.charAt(i);
			
        if (parenthesesMapLeft.containsKey(ch))  {
			
            stack.push(str.charAt(i));
				
        
			}  else if (parenthesesMapRight.containsKey(ch))  {
			
            if (! stack.isEmpty() && parenthesesMapLeft.get(stack.peek()).equals(str.charAt(i)))  {
				
                result =  true;
					
            
				} else  {
				
                return false;
					
            
				}
        
			}
    
		}
    if (! stack.isEmpty()) return false;
		 
    return result;
		

	}


}