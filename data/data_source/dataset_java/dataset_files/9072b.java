public class GPTCloneBench  {

 public static boolean isBalanced (String str)  {
	boolean result = true;
		
    if (str.length () < 2) return false;
		
    Stack < Character > st = new Stack < > ();
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        char ch = str.charAt(i);
			
        if (parenthesesMapLeft.containsKey(ch))  {
			
            st.push(str.charAt(i));
				
        
			} else if (parenthesesMapRight.containsKey(ch))  {
			
            if (st.isEmpty() || !parenthesesMapLeft.get(st.pop()).equals(str.charAt(i)))  {
				
                return false;
					
            
				} else  {
				
                result = true;
					
            
				}
        
			}
    
		}
    if (! st.isEmpty()) return false;
		 
    return result;
		

	}


}