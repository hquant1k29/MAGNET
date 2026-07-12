public class GPTCloneBench  {

 public boolean isBalanced(String str)  {
	
    Map<Character, Character> bracketMapping = new HashMap<Character, Character>();
		
    bracketMapping.put('(', ')');
		
    bracketMapping.put('[', ']');
		
    bracketMapping.put(' {
		', '
		}');
		    Stack<Character> openBrackets = new Stack<>();
		    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        Character character = str.charAt(i);
			
        if (bracketMapping.containsKey(character))
            openBrackets.push(str.charAt(i));
			
        else if (bracketMapping.containsValue(character)) 
			if (openBrackets.isEmpty() || bracketMapping.get(openBrackets.pop()) != character) 
				return false;
			
    
		}
    return openBrackets.isEmpty();
		

	}


}