public class GPTCloneBench  {

public static boolean isBalanced (String str)  {
	
    boolean result = false;
		
    if (str.length () < 2) return false;
		
    List<Character> ll = new LinkedList<>();
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        char ch = str.charAt(i);
			
        if (! parenthesesMapRight.containsKey (ch) && ! parenthesesMapLeft.containsKey (ch))  {
			
            continue;
				
        
			}
        if (parenthesesMapLeft.containsKey (ch))  {
			
            ll.add(ch);
				
        
			} else  {
			
            if (! ll.isEmpty () && ll.remove (ll.size() - 1) == parenthesesMapRight.get (ch).charValue ())  {
				
                result = true;
					
            
				} else  {
				
                return false;
					
            
				}
        
			}
    
		}
    if (! ll.isEmpty ()) return result = false;
		
    return result;
		

	}


}