public class GPTCloneBench  {

boolean isPalindrome (String parameter)  {
	
    int size = parameter.length ();
		
    for (int i = 0;
		
    i < (size / 2);
		 ++ i)  {
		
        if (parameter.charAt (i) != parameter.charAt (size - i - 1))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}