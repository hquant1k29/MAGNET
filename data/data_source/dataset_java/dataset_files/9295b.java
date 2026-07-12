public class GPTCloneBench  {

 public boolean isBalanced(String strExpression)  {
	
    HashMap<Character, Character> bracketPairs = new HashMap<>();
		
    bracketPairs.put('(', ')');
		
    bracketPairs.put('[', ']');
		
    bracketPairs.put(' {
		', '
		}');
		
    Stack<Character> brackets = new Stack<>();
		    for (int i = 0;
		 i < strExpression.length();
		 i++)  {
		
        if (bracketPairs.containsKey(strExpression.charAt(i)))
            brackets.push(strExpression.charAt(i));
			
        else if (bracketPairs.containsValue(strExpression.charAt(i)))
            if (brackets.isEmpty() || bracketPairs.get(brackets.pop()) != strExpression.charAt(i))
                return false;
			
    
		}    return brackets.isEmpty();
		

	}


}