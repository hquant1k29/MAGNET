public class GPTCloneBench  {

 public boolean isBalanced(String string)  {
	
    Map<Character, Character> mapping = new HashMap<>();
		
    mapping.put('(', ')');
		
    mapping.put('[', ']');
		
    mapping.put(' {
		', '
		}');
		
    Stack<Character> openBrackets = new Stack<>();
		    for (int i = 0;
		 i < string.length();
		 i++)  {
		
        Character character = string.charAt(i);
			
        if (mapping.containsKey(character)) openBrackets.push(character);
			
        else if (mapping.containsValue(character)) 
			if (openBrackets.isEmpty() || mapping.get(openBrackets.pop()) != character) 
				return false;
			
    
		}
    return openBrackets.isEmpty();
		

	}


}