public class GPTCloneBench  {

 public boolean isBalanced(String expression)  {
	
    Map<Character, Character> BalancesMap = new HashMap<Character, Character>();
		
    BalancesMap.put('(', ')');
		
    BalancesMap.put('[', ']');
		
    BalancesMap.put(' {
		', '
		}');
		
    Stack<Character> stack = new Stack<Character>();
		
    for (int i = 0;
		 i < expression.length();
		 i++)  {
		
        if (BalancesMap.containsKey(expression.charAt(i)))
            stack.push(expression.charAt(i));
			
        else if (BalancesMap.containsValue(expression.charAt(i))) 
			if (stack.isEmpty() || BalancesMap.get(stack.pop()) != expression.charAt(i))
                return false;
			
    
		}
    if (stack.isEmpty()) return true;
		
    else return false;
		

	} 


}