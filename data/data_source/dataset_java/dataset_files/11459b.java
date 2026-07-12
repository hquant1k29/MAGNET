public class GPTCloneBench  {

 private static Character findFirstCharacter (String s)  {
	 
    Set<Character> seen = new HashSet<Character>();
		
    Character f = Character.MAX_VALUE;
		
    for (int i=0;
		 i < s.length();
		 i++)  {
		
        char c = s.charAt(i);
			
        if (seen.contains(c))  {
			
            if (c < f)
                f = c;
				
        
			} else  {
			
            seen.add(c);
				
        
			}
    
		}
    return f == Character.MAX_VALUE ? '_' : f;
		

	} 


}