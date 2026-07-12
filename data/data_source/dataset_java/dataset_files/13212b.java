public class GPTCloneBench  {

private static char findFirstCharacter(String s)  {
	
    char[] arr = s.toCharArray();
		
    for (char c : arr)  {
		
        if(s.indexOf(c) == s.lastIndexOf(c))  {
			
            return c;
				
        
			}
    
		}
    return '_';
		

	}


}