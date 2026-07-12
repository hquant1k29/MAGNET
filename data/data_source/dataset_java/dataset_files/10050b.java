public class GPTCloneBench  {

 public boolean isBalanced(String string)  {
	
    Map<Character, Character> brackets = new HashMap<>();
		
    brackets.put('(', ')');
		
    brackets.put('[', ']');
		
    brackets.put(' {
		', '
		}');
		    Stack<Character> bracketStack = new Stack<>();
		    for (int i = 0;
		 i < string.length();
		 i++)  {
		
        char curChar = string.charAt(i);
			
        if (brackets.containsKey(curChar)) bracketStack.push(curChar);
			
        else if (brackets.containsValue(curChar))  {
			
            if (bracketStack.empty()) return false;
				
            else  {
				
                char openedBracket = bracketStack.pop();
					
                char closedBracket = brackets.get(openedBracket);
					
                if (closedBracket != curChar) return false;
					
            
				}
        
			}
    
		}
    if (bracketStack.isEmpty()) return true;
		
    return false;
		

	}


}