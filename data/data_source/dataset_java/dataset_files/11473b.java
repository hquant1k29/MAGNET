public class GPTCloneBench  {

 private static Character findFirstCharacter (String s)  {
	 
    char firstUnique = Character.MAX_VALUE;
		
    Set<Character> seenChars = new HashSet<>();
		    for (int i = 0;
		 i < s.length ();
		 i++)  {
		
        char character = s.charAt (i);
			        if (! seenChars.contains (character))  {
			
            firstUnique = character;
				
            seenChars.add (character);
				
        
			} else  {
			
            firstUnique = Character.MAX_VALUE;
				
        
			}
    
		}
    return firstUnique == Character.MAX_VALUE ? '_' : firstUnique;
		

	} 


}