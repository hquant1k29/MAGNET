public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	if (one.length() == two.length())  {
		
	  int[] letters = new int[128];
			
	 
	  for (char c : one.toLowerCase().toCharArray())  {
			
	    letters[c]++;
				
	  
			}
	 
	  for (char c : two.toLowerCase().toCharArray())  {
			
	    letters[c]--;
				
	  
			}
	 
	  for (int i : letters)  {
			
	    if (i != 0)  {
				
	      return false;
					
	    
				}
	  
			}
	 
	  return true;
			
	  
		}

	}


}