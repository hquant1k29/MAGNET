public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    int right = str.length() - 1;
		
    int left = 0;
		
    while (left < right)  {
		
        if(str.charAt(left) == str.charAt(right))  {
			
            left++;
				
            right--;
				
        
			}
        else 
            return false;
			
    
		}
    return true;
		

	}


}