public class GPTCloneBench  {

public static boolean isBalanced(String str)  {
	
    char[] c = str.toCharArray();
		
    Stack<Character> s = new Stack<>();
		
    for (int i = 0;
		 i < c.length;
		 i++)  {
		
        if(parenthesesMapLeft.containsKey(c[i])) {
			
            s.add(c[i]);
				
        
			} 
        else if(parenthesesMapRight.containsKey(c[i])) {
			
            if(s.isEmpty())  {
				
                return false;
					 
            
				}
            if(c[i] != parenthesesMapRight.get(s.peek())) {
				
                return false;
					
            
				}
            s.pop();
				
        
			}
		}
    return s.isEmpty();
		

	}


}