public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    char[] bracketArray = str.toCharArray();
		
    Stack<Character> s = new Stack<>();
		
    char ch;
		
    for (int i = 0;
		 i < bracketArray.length;
		 i++)  {
		
        if(parenthesesMapLeft.containsKey(bracketArray[i]) || parenthesesMapRight.containsKey(bracketArray[i]))  {
			
            if (parenthesesMapLeft.containsKey(bracketArray[i]))  {
				
                s.push(bracketArray[i]);
					
                continue;
					
            
				} else  {
				
                if (s.isEmpty())
                    return false;
					
                else if ( !s.pop().equals(parenthesesMapRight.get(bracketArray[i])))
                    return false;
					
            
				}
        
			}
    
		} 
    if (s.isEmpty())
        return true;
		 
    else 
        return false;
		

	}


}