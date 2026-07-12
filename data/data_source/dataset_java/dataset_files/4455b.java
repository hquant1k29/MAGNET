public class GPTCloneBench  {

public static boolean isBalanced (String str)  {
	
    boolean result = false;
		
    if (str.length () < 2) return false;
		
    Vector<Character> v = new Vector<Character>();
		
    for (int i = 0;
		 i < str.length ();
		 i ++)  {
		
        char ch = str.charAt (i);
			
        if (! parenthesesMapRight.containsKey (ch) && ! parenthesesMapLeft.containsKey (ch))  {
			
            continue;
				
        
			}
        if (parenthesesMapLeft.containsKey (ch))  {
			
            v.add(ch);
				
        
			} else  {
			
            if (! v.isEmpty () && v.remove(v.size()-1) == parenthesesMapRight.get (ch).charValue ())  {
				
                result = true;
					
            
				} else  {
				
                return false;
					
            
				}
        
			}
    
		}
    if (! v.isEmpty ()) return result = false;
		
    return result;
		

	}


}