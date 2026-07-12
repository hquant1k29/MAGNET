public class GPTCloneBench  {

 public static boolean isBalanced (String str)  {
	boolean result = true;
		
    if (str.length () < 2) return false;
		
    Stack < Character > stk = new Stack < > ();
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        char ch = str.charAt(i);
			
        if (parenthesesMapRight.containsKey(ch))  {
			
            if (stk.isEmpty() || !parenthesesMapLeft.get(stk.pop()).equals(str.charAt(i)))  {
				
                return false;
					
            
				} else  {
				
                result = true;
					
            
				}
        
			} else if (parenthesesMapLeft.containsKey(ch))  {
			
            stk.push(str.charAt(i));
				
        
			}
    
		}
    if (! stk.isEmpty()) return false;
		 
    return result;
		

	}


}