public class GPTCloneBench  {

  public static boolean isBalanced(String brackets)  {
	
    if (brackets.length() % 2 != 0) {
		
        return false;
			
    
		}
    HashMap<Character, Character> hm = new HashMap<>();
		
    hm.put(' {
		', '
		}');
		
    hm.put('(', ')');
		
    hm.put('[', ']');
		
    Deque<Character> stack = new ArrayDeque<>();
		
    for (int i = 0;
		 i < brackets.length();
		 i++)  {
		
        char ch = brackets.charAt(i);
			
        if (hm.containsKey(ch)) {
			
            stack.push(hm.get(ch));
				
        
			}
        else if (stack.isEmpty() || stack.peek() != ch) {
			
            return false;
				
        
			}
        else  {
			
            stack.pop();
				
        
			}
    
		}
    return (stack.isEmpty());
		

	}


}