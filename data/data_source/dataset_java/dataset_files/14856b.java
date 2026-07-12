public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
	if (one.length () == two.length ())  {
		
	  int[] letters = new int[128];
			
	  for (int i = 0;
			 i < one.length ();
			 i++)  {
			
	    letters [Character.toLowerCase (one.charAt (i))]++;
				
	  
			}
	  for (int i = 0;
			 i < two.length ();
			 i++)  {
			
	    letters [Character.toLowerCase (two.charAt (i))]--;
				
	  
			}
	  for (int i = 0;
			 i < 128;
			 i++)  {
			
	    if (letters [i] != 0)
	      return false;
				
	  
			}
	  return true;
			
	
		}

	}


}