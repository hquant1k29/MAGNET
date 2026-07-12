public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
	  String positive = first.toLowerCase();
		
	  String negative = second.toLowerCase();
		
	  if (positive.length() != negative.length())  {
		
	    return false;
			
	  
		}
	  char[] pos = positive.toCharArray();
		
	  char[] neg = negative.toCharArray();
		
	  int[] count = new int[26];
		
	  for (char c : pos)  {
		
	    count[c-97]++;
			
	  
		}
	  for (char c : neg)  {
		
	    count[c-97]--;
			
	  
		}
	  for (int n : count)  {
		
	    if (n != 0)  {
			
	      return false;
				
	    
			}
	  
		}
	  return true;
		

	}


}