public class GPTCloneBench  {

 private static Character findFirstCharacter (String s)  {
	 
    Set<Character> seen = new HashSet<Character>();
		
    Set<Character> single = new HashSet<Character>();
		
    for (int i=0;
		 i < s.length();
		 i++)  {
		
        char c = s.charAt(i);
			
        if (seen.contains(c))  {
			
            single.remove(c);
				
        
			} else  {
			
            seen.add(c);
				
            single.add(c);
				
        
			}
    
		}
    if (!single.isEmpty())  {
		
        return single.iterator().next();
			
    
		}
    return '_';
		

	}


}