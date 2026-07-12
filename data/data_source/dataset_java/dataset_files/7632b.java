public class GPTCloneBench  {

 public boolean isBalanced(String expression)  {
	    Map<Character, Character> bracketsPair = new HashMap<>();
		
    bracketsPair.put('(', ')');
		
    bracketsPair.put('[', ']');
		
    bracketsPair.put(' {
		', '
		}');
		    Stack<Character> openingBrackets = new Stack<>();
		    for (int i = 0;
		 i < expression.length();
		 i++)  {
		
        if (bracketsPair.containsKey(expression.charAt(i)))
            openingBrackets.push(expression.charAt(i));
			
        if (bracketsPair.containsValue(expression.charAt(i))) 
			if (openingBrackets.isEmpty() || bracketsPair.get(openingBrackets.pop()) != expression.charAt(i))
                return false;
			
    
		}    if (openingBrackets.isEmpty()) return true;
		
    else return false;
		

	}


}