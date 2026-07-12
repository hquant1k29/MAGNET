public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
	  String pos = first.toLowerCase();
		
	  String neg = second.toLowerCase();
		
	  if (pos.length() != neg.length())  {
		
	    return false;
			
	  
		}
	  int[] alphabet = new int[26];
		
	  for (int i = 0;
		 i < pos.length();
		 i++)  {
		
	    char c = pos.charAt(i);
			
	    alphabet[c - 'a'] += 1;
			
	  
		}
	  for (int i = 0;
		 i < neg.length();
		 i++)  {
		
	    char c = neg.charAt(i);
			
	    alphabet[c - 'a'] -= 1;
			
	    if (alphabet[c - 'a'] < 0)  {
			
	      return false;
				
	    
			}
	  
		}
	  return true;
		

	}


}