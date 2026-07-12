public class GPTCloneBench  {

public boolean isBalanced(String strExpression)  {
	
    Stack<Character> stk = new Stack<Character>();
		
    HashMap<Character, Character> dict = new HashMap<Character, Character>();
		
    dict.put(')', '(');
		
    dict.put(']', '[');
		
    dict.put('
	}', ' {
	');
		    for (Character c : strExpression.toCharArray())  {
		
        if (dict.containsKey(c) && !stk.isEmpty() && dict.get(c) == stk.peek())  {
			
            stk.pop();
				
        
			} else  {
			
            stk.push(c);
				
        
			}
    
		}
    return stk.isEmpty();
		

	}


}