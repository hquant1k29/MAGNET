public class GPTCloneBench  {

public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    char arr1 [] = s1.toCharArray ();
		
    char arr2 [] = s2.toCharArray ();
		
    Arrays.sort (arr1);
		
    Arrays.sort (arr2);
		
    Map<Character, Integer> map = new HashMap<>();
		
    for (char c : arr1)  {
		
        if (map.containsKey (c))  {
			
            int count = map.get(c);
				
            map.put (c, count + 1);
				
        
			} else  {
			
            map.put (c, 1);
				
        
			}    
    
		}
    for (char c : arr2)  {
		
        if (map.containsKey (c))  {
			
            int count = map.get (c);
				
            count--;
				
            if (count < 0)  {
				
                return false;
					
            
				}
            map.put (c, count);
				
        
			} else  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}