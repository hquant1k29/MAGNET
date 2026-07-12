public class GPTCloneBench  {

public boolean isBalanced(String strExpression)  {
	
    Stack<Character> stk = new Stack<>();
		
    HashMap<Character, Character> mappings = new HashMap<>();
		
    mappings.put(')', '(');
		
    mappings.put(']', '[');
		
    mappings.put('
	}', ' {
	');
		
    for (int i = 0;
		 i < strExpression.length();
		 i++)  {
		
        char c = strExpression.charAt(i);
			
        if (mappings.containsKey(c))  {
			
            char topElement = stk.empty() ? '#' : stk.pop();
				
            if (topElement != mappings.get(c)) 
                return false;
				
        
			} else  {
			
            stk.push(c);
				
        
			}
    
		}
    return stk.empty();
		

	}


}