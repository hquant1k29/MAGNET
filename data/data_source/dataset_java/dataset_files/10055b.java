public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
	  String pos = first.toLowerCase();
		
	  String neg = second.toLowerCase();
		
	  if (pos.length() != neg.length())  {
		
	    return false;
			
	  
		}
	  char[] posArray = pos.toCharArray();
		
	  char[] negArray = neg.toCharArray();
		
	  Arrays.sort(posArray);
		
	  Arrays.sort(negArray);
		
	  for (int i = 0;
		 i < pos.length();
		 i++)  {
		
	    if (posArray[i] != negArray[i])  {
			
	      return false;
				
	    
			}
	  
		}
	  return true;
		

	}


}