public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    if (str == null || str.isEmpty())
        return true;
		
    Stack<Character> s = new Stack<>();
		
    for (char bracket : str.toCharArray())  {
		
        if (parenthesesMapLeft.containsKey(bracket))  {
			
            s.push(bracket);
				
        
			} else if (parenthesesMapRight.containsKey(bracket))  {
			
            if (s.isEmpty() || !s.peek().equals(parenthesesMapRight.get(bracket)))  {
				
                return false;
					
            
				}
            s.pop();
				
        
			}
    
		}
    return s.isEmpty();
		

	}


}