public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    int start = 0;
		
    int end = str.length()-1;
		
    while (start < end) {
		
        char first = str.charAt(start);
			
        char last = str.charAt(end);
			
        if(first != last) {
			
            return false;
				
        
			}
        start++;
			
        end--;
			
    
		}
    return true;
		

	}


}