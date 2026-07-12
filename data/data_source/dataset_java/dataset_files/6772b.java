public class GPTCloneBench  {

 public boolean isBalanced(String input)  {
	
    Map<Character, Character> bracketPair = new HashMap<>();
		
    bracketPair.put('(', ')');
		
    bracketPair.put('[', ']');
		
    bracketPair.put(' {
		', '
		}');
		
    Stack<Character> openBrackets = new Stack<>();
		    for (int i = 0;
		 i < input.length();
		 i++)  {
		
        if (bracketPair.containsKey(input.charAt(i)))
            openBrackets.push(input.charAt(i));
			        else if (bracketPair.containsValue(input.charAt(i))) 
			if (openBrackets.isEmpty() || bracketPair.get(openBrackets.pop()) != input.charAt(i))
                return false;
			
    
		}    return openBrackets.isEmpty();
		

	}


}