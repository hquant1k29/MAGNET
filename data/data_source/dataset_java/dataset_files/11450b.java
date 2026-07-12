public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
	  String positive = first.toLowerCase();
		
	  String negative = second.toLowerCase();
		
	  if (positive.length() != negative.length())  {
		
	    return false;
			
	  
		}
	  int[] count = new int[26];
		
	  for (int i = 0;
		 i < positive.length();
		 i++)  {
		
	    int pos = (positive.charAt(i) - 'a');
			 
	    count[pos]++;
			
	    int neg = (negative.charAt(i) - 'a');
			
	    count[neg]--;
			
	  
		}	  for (int i : count)  {
		
	    if (i > 0)  {
			
	      return false;
				
	    
			}
	  
		}
	  return true;
		

	}


}