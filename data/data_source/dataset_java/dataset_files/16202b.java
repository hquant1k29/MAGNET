public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
	  String pos = first.toLowerCase();
		
	  String neg = second.toLowerCase();
		
	  if (pos.length() != neg.length())  {
		
	    return false;
			
	  
		}
	  Map<Character, Integer> counts = new HashMap<>();
		
	  for (char c : pos.toCharArray())  {
		
	    if (counts.containsKey(c))  {
			
	      counts.put(c, counts.get(c) + 1);
				
	    
			} else  {
			
	      counts.put(c, 1);
				
	    
			}
	  
		}
	  for (char c : neg.toCharArray())  {
		
	    if (counts.containsKey(c))  {
			
	      counts.put(c, counts.get(c) - 1);
				
	    
			} else  {
			
	      return false;
				
	    
			}
	  
		}
	  for (int num : counts.values())  {
		
	    if (num != 0)  {
			
	      return false;
				
	    
			}
	  
		}
	  return true;
		

	}


}