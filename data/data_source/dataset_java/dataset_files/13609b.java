public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
	if (one.length() == two.length())  {
		
	  int[] array1 = new int[128];
			
	  int[] array2 = new int[128];
			
	 
	  for (int i = 0;
			 i < one.length();
			 i++)  {
			
	    array1[one.charAt(i)]++;
				
	  
			}
	 
	  for (int i = 0;
			 i < two.length();
			 i++)  {
			
	    array2[two.charAt(i)]++;
				
	  
			}
	 
	  if (Arrays.equals(array1, array2))  {
			
	    return true;
				
	  
			}
	 
	  return false;
			
	
		}

	}


}