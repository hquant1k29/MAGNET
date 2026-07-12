public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    int begin = 0;
		
    int end = str.length()-1;
		
 
    while(begin < end) {
		
        if(str.charAt(begin) != str.charAt(end))
        return false;
			
        
        begin++;
			
        end--;
			
    
		}
    return true;
		

	}


}