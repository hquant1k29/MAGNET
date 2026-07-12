public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    if (str == null || str.isEmpty())  {
		
        return true;
			
    
		}
    LinkedList<Character> stack = new LinkedList<>();
		
    for (char currentChar : str.toCharArray())  {
		
        if (parenthesesMapRight.containsKey(currentChar) || parenthesesMapLeft.containsKey(currentChar))  {
			
            if (parenthesesMapLeft.containsKey(currentChar))  {
				
                stack.addFirst(currentChar);
					
            
				} else if (stack.size() == 0 || !stack.removeFirst().equals(parenthesesMapRight.get(currentChar)))  {
				
                return false;
					
            
				}
        
			}
    
		}
    return stack.isEmpty();
		

	}


}