public class GPTCloneBench  {

 static String removeDuplicates (String s)  {
	
    Set<String> noDupes = new HashSet<>();
		
    for (int i = 0;
		 i < s.length ();
		 i ++)  {
		
        noDupes.add(String.valueOf(s.charAt(i)));
			
    
		}
    return new String(noDupes.toString());
		

	}


}