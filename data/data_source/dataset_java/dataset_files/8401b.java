public class GPTCloneBench  {

 static String removeDuplicates(String s)  {
	
    StringBuilder noDupes = new StringBuilder();
		
    for (int i = 0;
		 i < s.length();
		 i ++)  {
		
        char c = s.charAt(i);
			
        if (!noDupes.toString().contains(""+c))  {
			
            noDupes.append(c);
				
        
			}
    
		}
    return noDupes.toString ();
		

	}


}