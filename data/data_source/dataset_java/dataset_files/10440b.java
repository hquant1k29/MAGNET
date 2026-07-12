public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    if (str == null || (str.length() % 2) == 1) return false;
		
    char[] stack = new char[str.length() / 2];
		
    char c;
		
    for(char ch: str.toCharArray())  {
		
        if(parenthesesMapRight.containsKey(ch) || parenthesesMapLeft.containsKey(ch))  {
			
            if (parenthesesMapLeft.containsKey(ch))  {
				
                stack[++c] = ch;
					
            
				} else if (c >= 0 && stack[c--] != parenthesesMapRight.get(ch))  {
				
                return false;
					
            
				}
        
			}
    
		}
    return c == -1;
		

	}


}