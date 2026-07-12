public class GPTCloneBench  {

 public static String removeAdjacentDuplicates(String input) {
	
    Stack<Character> stack = new Stack<>();
		    stack.push(input.charAt(0));
		
    
    for(int i = 1;
		 i < input.length();
		 i++) {
		
        if(stack.empty() || stack.peek()!=input.charAt(i))
            stack.push(input.charAt(i));
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    while(!stack.empty()) {
		
        sb.append(stack.pop());
			
    
		}
    return sb.reverse().toString();
		

	}


}