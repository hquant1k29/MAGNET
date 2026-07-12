public class GPTCloneBench  {

static String removeDuplicates (String s)  {
	
    StringBuilder noDupes = new StringBuilder ();
		
    for (int i = 0;
		 i < s.length ();
		 i++)  {
		
        int index = noDupes.indexOf(s.charAt(i) + "");
			
        if(index == -1)  {
			
            noDupes.append(s.charAt(i));
				
        
			}
    
		}
    return noDupes.toString ();
		

	}


}