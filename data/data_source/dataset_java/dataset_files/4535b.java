public class GPTCloneBench  {

 public boolean isBalanced(String syntax)  {
	
    Map<Character, Character> balanceMap = new HashMap<Character, Character>();
		
    balanceMap.put('(', ')');
		
    balanceMap.put('[', ']');
		
    balanceMap.put(' {
		', '
		}');
		
    Stack<Character> stack = new Stack<Character>();
		    for (int i = 0;
		 i < syntax.length();
		 i++)  {
		
        if (balanceMap.containsKey(syntax.charAt(i)))
            stack.push(syntax.charAt(i));
			
        else if (balanceMap.containsValue(syntax.charAt(i)))
            if (stack.empty() || balanceMap.get(stack.pop()) != syntax.charAt(i))
                return false;
			
    
		}
    if (stack.isEmpty()) return true;
		
    else return false;
		

	}


}