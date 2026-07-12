public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    if (str.isEmpty())
        return true;
		    Deque<Character> stack = new LinkedList<>();
		    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        char current = str.charAt(i);
			
        if(parenthesesMapLeft.containsKey(current)) {
			
            stack.push(current);
				
        
			} else if(parenthesesMapRight.containsKey(current)) {
			
            if (stack.isEmpty() || stack.pop() != parenthesesMapRight.get(current))
                return false;
				
        
			}
    
		}    return stack.isEmpty();
		

	}


}