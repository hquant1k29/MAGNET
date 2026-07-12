public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
	if (one.length() == two.length())  {
		
	   String s0 = one.toLowerCase();
			 
	   String s1 = two.toLowerCase();
				   s0 = s0.replaceAll("\\s+", "");
			
	   s1 = s1.replaceAll("\\s+", "");
				   Char[] oneChars = s0.toCharArray();
			 
	   Char[] twoChars = s1.toCharArray();
			 	   Arrays.sort(oneChars);
			
	   Arrays.sort(twoChars);
				   return Arrays.equals(oneChars, twoChars);
			
	
		}

	}


}