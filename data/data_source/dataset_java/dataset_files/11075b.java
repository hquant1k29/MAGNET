public class GPTCloneBench  {

 private static Character findFirstCharacter (String s)  {
	 
    Character c = Character.MIN_VALUE;
		
    Set<Character> seenChars = new HashSet<>();
		    for (int i = 0;
		 i < s.length ();
		 i++)  {
		
        char character = s.charAt (i);
			        if (! seenChars.contains (character))  {
			
            c = character;
				
            seenChars.add (character);
				
        
			} else  {
			
            c = Character.MIN_VALUE;
				
        
			}
    
		}
    return c == Character.MIN_VALUE ? '_' : c;
		

	} 


}