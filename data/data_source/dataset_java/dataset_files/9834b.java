public class GPTCloneBench  {

private static String merge (String...strings)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int edit;
		
    edit = 0;
		
    while (edit < strings.length)  {
		
        for (int i = 0;
			 i < strings.length;
			 i++)  {
			
            if (edit < strings[i].length())  {
				
                sb.append(strings[i].charAt(edit));
					
            
				}
        
			}
        edit++;
			
    
		}
    return sb.toString ();
		

	}


}