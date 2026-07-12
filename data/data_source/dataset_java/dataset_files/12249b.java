public class GPTCloneBench  {

 private static Character findFirstCharacter (String s)  {
	 
    LinkedHashSet<Character> seenChars = new LinkedHashSet<>();
		    for (int i = 0;
		 i < s.length ();
		 i++ )  {
		
        char character = s.charAt (i);
			        if (seenChars.contains (character))  {
			
            seenChars.remove (character);
				
        
			} else  {
			
            seenChars.add (character);
				
        
			}
    
		}
    return seenChars.isEmpty () ? '_' : seenChars.iterator ().next ();
	}


}