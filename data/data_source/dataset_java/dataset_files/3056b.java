public class GPTCloneBench  {

public static boolean isBalanced (String str)  {
	
    boolean result = false;
		
    if (str.length () < 2) return false;
		
    PriorityQueue <Character> pq = new PriorityQueue<>();
		
    for (int i = 0;
		 i < str.length ();
		 i ++)  {
		
        char ch = str.charAt (i);
			
        if (! parenthesesMapRight.containsKey (ch) && ! parenthesesMapLeft.containsKey (ch))  {
			
            continue;
				
        
			}
        if (parenthesesMapLeft.containsKey (ch))  {
			
            pq.offer(ch);
				
        
			} else  {
			
            if (! pq.isEmpty () && pq.remove() == parenthesesMapRight.get (ch).charValue ())  {
				
                result = true;
					
            
				} else  {
				
                return false;
					
            
				}
        
			}
    
		}
    if (! pq.isEmpty ()) return result = false;
		
    return result;
		

	}


}