public class GPTCloneBench  {

private static char findFirstCharacter(String s)  {
	
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        if (s.lastIndexOf(s.charAt(i)) == i && s.indexOf(s.charAt(i)) == i)  {
			
          return s.charAt(i);
				
        
			}
    
		}
    return '_';
		

	}


}