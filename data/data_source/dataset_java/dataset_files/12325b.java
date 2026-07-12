public class GPTCloneBench  {

 public static boolean contains(String a, String b)  {
	
    if (a.length() != b.length()) 
        return false;
		 
  
    // Store count of all  
    // characters of second String 
    int count[] = new int[256];
		 
    int i;
		 
    for (i = 0;
		 i < b.length();
		 i++) 
        count[b.charAt(i)]++;
		 
  
    // Find count of characters of 
    // first String 
    for (i = 0;
		 i < a.length();
		 i++)  {
		 
        if (count[a.charAt(i)] == 0) 
            return false;
			 
  
        count[a.charAt(i)]--;
			 
    
		} 
  
    return true;
		

	}


}