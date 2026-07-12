public class GPTCloneBench  {

 public boolean isBalanced(String expression)  {
	
    Map<Character, Character> balancedChars = new HashMap<>();
		
    balancedChars.put('(', ')');
		
    balancedChars.put('[', ']');
		
    balancedChars.put(' {
		', '
		}');
		
    Stack<Character> openBrackets = new Stack<>();
		    for (int i = 0;
		 i < expression.length();
		 i++)  {
		
        Character character = expression.charAt(i);
			
        if (balancedChars.containsKey(character)) openBrackets.push(character);
			
        else if (balancedChars.containsValue(character)) 
			if (openBrackets.isEmpty() || balancedChars.get(openBrackets.pop()) != character) 
				return false;
			
    
		}
    return openBrackets.isEmpty();
		

	}


}