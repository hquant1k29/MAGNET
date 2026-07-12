public class GPTCloneBench  {

 boolean isPalindrome (String s)  {
	
    int n = s.length ();
		
    while (n-- > 0)  {
		
        if (s.charAt (n/2) != s.charAt (n-n/2-1))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}