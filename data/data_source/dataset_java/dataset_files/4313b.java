public class GPTCloneBench  {

public static boolean areAnagrams (String one, String two)  {
	
    if (one.length () == two.length ())  {
		
        String s0 = one.toUpperCase ();
			
        String s1 = two.toUpperCase ();
			
        Hashmap< Character, Integer > chars = new Hashmap< Character, Integer > (one.length());
			
        Integer current;
			
        for (char c : s0.toCharArray ())  {
			
            current = chars.get (c);
				
            current = Integer.valueOf (current != null ? current + 1 : 1);
				
            chars.put (c, current);
				
        
			}
        for (char c : s1.toCharArray ())  {
			
            current = chars.get (c);
				
            if (current == null)  {
				
                return false;
					
            
				} else  {
				
                current --;
					
                chars.put (c, current);
					
            
				}
        
			}
        for (Integer i : chars.values ())  {
			
            if (i != 0)  {
				
                return false;
					
            
				}
        
			}
        return true;
			
    
		} else  {
		
        return false;
			
    
		}

	}


}