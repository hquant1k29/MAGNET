public class GPTCloneBench  {

  static String removeDuplicates (String s)  {
	
    Set<Character> noDupes = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < s.length ();
		 i ++)  {
		
        char c = s.charAt(i);
			
        noDupes.add(c);
			
    
		}
    return new String(noDupes.toString());
		

	}


}