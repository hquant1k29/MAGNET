public class GPTCloneBench  {

public static boolean isBalanced (String str)  {
	
    boolean result = false;
		
    if (str.length () < 2) return false;
		
    Queue<Character> queue = new LinkedList<>();
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        char ch = str.charAt(i);
			
        if (! parenthesesMapRight.containsKey (ch) && ! parenthesesMapLeft.containsKey (ch))  {
			
            continue;
				
        
			}
        if (parenthesesMapLeft.containsKey (ch))  {
			
            queue.offer(ch);
				
        
			} else  {
			
            if (! queue.isEmpty() && queue.remove() == parenthesesMapRight.get (ch).charValue())  {
				
                result = true;
					
            
				} else  {
				
                return false;
					
            
				}
        
			}
    
		}
    if (! queue.isEmpty()) return result = false;
		
    return result;
		

	}


}