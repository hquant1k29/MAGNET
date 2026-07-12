public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
	if (one.length() == two.length())  {
		
	  char[] oneChars = one.toLowerCase().toCharArray();
			
	  char[] twoChars = two.toLowerCase().toCharArray();
			
	 
	  Arrays.sort(oneChars);
			
	  Arrays.sort(twoChars);
			
	 
	  return Arrays.equals(oneChars, twoChars);
			
	
		}

	}


}