public class GPTCloneBench  {

  private static boolean isPermutation(String a, String b)  {
	
    if (a == null || b == null || a.length() != b.length()) 
        return false;
		 
      
    while (a.length() != 0 && b.length() != 0)  {
		 
          
        int aFirstChar = a.charAt(0);
			 
        int bFirstChar = b.charAt(0);
			 
          
        int aIndex = a.indexOf(bFirstChar);
			 
        int bIndex = b.indexOf(aFirstChar);
			 
          
        //assuming both Strings contains only English alphabets 
        if (aIndex == -1 || bIndex == -1 || aIndex != bIndex)  
            return false;
			 
          
        String aRemaining = a.substring(1);
			 
        String bRemaining = b.substring(1);
			 
          
        return isPermutation(aRemaining, bRemaining);
			 
    
		} 
      
    return true;
		 

	}


}