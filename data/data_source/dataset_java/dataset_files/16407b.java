public class GPTCloneBench  {

  public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase();
		
	int n = str.length();
		
	boolean isPalindrome = true;
		
 
	for (int i = 0;
		 i < n/2;
		 ++i)  {
		 
    	if (str.charAt(i) != str.charAt(n - i - 1))  {
			 
        	isPalindrome = false;
				
        	break;
				
        
			} 
    
		}
    return isPalindrome;
		

	}


}