public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	if (one.length() == two.length())  {
		
	  char[] a = one.toLowerCase().toLowerCase().toCharArray();
			
	  char[] b = two.toLowerCase().toLowerCase().toCharArray();
			
	  Arrays.sort(a);
			
	  Arrays.sort(b);
			
	 
	  if (Arrays.equals(a, b))  {
			
	    return true;
				
	  
			} 
	  return false;
			
	  
		}

	}


}