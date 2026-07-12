public class GPTCloneBench  {

public static boolean isBalanced4(String str)  {
	
    boolean result = false;
		
    if (str.length() < 2)  {
		
        return false;
			
    
		}
    HashMap<Character, Character> parenthesesMapRight = new HashMap<>();
		 
    HashMap<Character, Character> parenthesesMapLeft = new HashMap<>();
		 
    parenthesesMapRight.put('
	}', ' {
	');
		
    parenthesesMapRight.put(']', '[');
		
    parenthesesMapRight.put(')', '(');
		
    parenthesesMapLeft.put(' {
		', '
		}');
		
    parenthesesMapLeft.put('[', ']');
		
    parenthesesMapLeft.put('(', ')');
		
    Stack<Character> stack = new Stack<>();
		
    for(int i = 0;
		 i < str.length();
		 i++)  {
		
        Character ch = str.charAt(i);
			
        if (!parenthesesMapRight.containsKey(ch) && !parenthesesMapLeft.containsKey(ch))  {
			
            continue;
				
        
			}
        if(parenthesesMapLeft.containsKey(ch))  {
			
            stack.push(ch);
				
        
			} else  {
			
            if(!stack.isEmpty() && stack.pop() == parenthesesMapRight.get(ch).charValue())  {
				
                result = true;
					
            
				} else  {
				
                return false;
					
            
				}
        
			}
    
		}
    if(!stack.isEmpty()) return result = false;
		
    return result;
		

	}


}