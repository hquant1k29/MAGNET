public class GPTCloneBench  {

boolean isPalindrome(String str)  {
	
    int len = str.length();
		
    int lastIndex = len - 1;
		
    for (int i = 0;
		 i < (len / 2);
		 i++)  {
		
        if (str.charAt(i) != str.charAt(lastIndex - i))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}