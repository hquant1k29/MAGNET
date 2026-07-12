public class GPTCloneBench  {

static String removeDuplicates (String s)  {
	
    Set <String> noDupes = new HashSet<>();
		
    for (int i = 0;
		 i < s.length ();
		 i ++)  {
		
        String ch = String.valueOf(s.charAt(i));
			
        noDupes.add(ch);
			
    
		}
    return String.join("", noDupes);
		

	}


}