public class GPTCloneBench  {

static String removeDuplicates (String s)  {
	
    Set<String> noDupes = new HashSet<> ();
		
    for (int i = 0;
		
    i < s.length ();
		 i ++)  {
		
        String si = s.substring (i, i + 1);
			
        noDupes.add (si);
			
    
		}
    return String.join("", noDupes);
		

	}


}