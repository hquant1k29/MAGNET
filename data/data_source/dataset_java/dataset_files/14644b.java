public class GPTCloneBench  {

 public static boolean isPalindrome(String str)  {
	
    str = str.toUpperCase();
		
    int end = str.length()-1;
		
    for(int i=0;
		 i<str.length() / 2;
		 i++, end--)  {
		
        if(str.charAt(i)!= str.charAt(end))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}