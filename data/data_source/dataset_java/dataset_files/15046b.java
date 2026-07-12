public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    boolean isValid = false;
		    if(str.length() < 2)  {
		
        return false;
			
    
		}    Stack<Character> stack = new Stack<>();
		    for(char ch : str.toCharArray())  {
		
        if(parenthesesMapRight.containsKey(ch) || parenthesesMapLeft.containsKey(ch))  {
			
            if(parenthesesMapLeft.containsKey(ch))  {
				
                stack.push(ch);
					
            
				} else  {
				
                isValid = (!stack.isEmpty() && stack.pop() == parenthesesMapRight.get(ch));
					
                if(!isValid) return false;
					
            
				}
        
			}
    
		}    return (isValid && stack.isEmpty());
		

	}


}