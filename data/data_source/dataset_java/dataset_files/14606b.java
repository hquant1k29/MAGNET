public class GPTCloneBench  {

  public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    int length = str.length();
		
	for(int i=0;
		 i<length/2;
		 ++i)  {
		
        if(str.charAt(i) != str.charAt(length-i-1))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}