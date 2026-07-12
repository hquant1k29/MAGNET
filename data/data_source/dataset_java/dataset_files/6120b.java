public class GPTCloneBench  {

static String removeDuplicates (String s)  {
	
    Set<String> noDupesSet = new HashSet<String>();
		
    StringBuilder noDupes = new StringBuilder ();
		
    for (int i = 0;
		 i < s.length ();
		 i ++)  {
		
        String si = s.substring (i, i + 1);
			
        if(!noDupesSet.contains(si))  {
			
            noDupesSet.add(si);
				
            noDupes.append (si);
				
        
			}
    
		}
    return noDupes.toString ();
		

	}


}