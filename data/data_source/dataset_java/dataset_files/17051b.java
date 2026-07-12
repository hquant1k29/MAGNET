public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	if (one.length() == two.length())  {
		
	  Map<Character, Integer> map = new HashMap<>();
			
	 
	  for (char c: one.toLowerCase().toCharArray())  {
			
	    if (map.containsKey(c))  {
				
	      map.put(c, map.get(c) + 1);
					
	    
				}
	    else  {
				
	      map.put(c, 1);
					
	    
				}
	  
			}
	 
	  for (char c : two.toLowerCase().toCharArray())  {
			
	    if (!map.containsKey(c))  {
				
	      return false;
					
	    
				}
	    else  {
				
	      int count = map.get(c);
					
	      if (count == 1)  {
					
		map.remove(c);
						
	      
					}
	      else  {
					
		map.put(c, count - 1);
						
	      
					}
	    
				}
	  
			}
	 
	  return map.isEmpty();
			
	  
		}

	}


}