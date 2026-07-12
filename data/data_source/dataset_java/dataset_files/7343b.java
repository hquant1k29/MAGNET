public class GPTCloneBench  {

 public static boolean isBalanced(String brackets)  {
	    HashMap<Character, Character> hm = new HashMap<>();
		
    hm.put(' {
		', '
		}');
		
    hm.put('(', ')');
		
    hm.put('[', ']');
		
    
    if (brackets.length() % 2 != 0) {
		
        return false;
			
    
		}
    Stack<Character> stack = new Stack<Character>();
		;
		
    for (int i = 0 ;
		 i < brackets.length();
		 i++)  {
		
        char ch = brackets.charAt(i);
			
        if (hm.get(ch) != null) {
			
            stack.push(hm.get(ch));
				
        
			} else if (stack.empty() || stack.pop() != ch)  {
			
            return false;
				
        
			}
    
		}
        return stack.empty();
		

	}


}