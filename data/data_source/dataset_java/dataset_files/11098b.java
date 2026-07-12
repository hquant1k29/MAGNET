public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    Stack<Character> stack = new Stack<>();
		
    for (char ch : str.toCharArray())  {
		
        if (parenthesesMapLeft.containsKey(ch))  {
			
            stack.push(ch);
				
        
			} else if (parenthesesMapRight.containsKey(ch))  {
			
            if (stack.isEmpty() || !stack.pop().equals(parenthesesMapRight.get(ch)))  {
				
                return false;
					
            
				}
        
			}
    
		}
    return stack.isEmpty();
		

	}


}