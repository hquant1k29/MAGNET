public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    Stack<Character> stack = new Stack<>();
		
    for (char ch : str.toCharArray())  {
		
        if (parenthesesMapLeft.keySet().contains(ch))  {
			
            stack.push(ch);
				
        
			} else if (parenthesesMapRight.keySet().contains(ch))  {
			
            if (stack.isEmpty() || stack.pop() != parenthesesMapRight.get(ch)) return false;
				
        
			}
    
		}
    return stack.isEmpty();
		

	}


}