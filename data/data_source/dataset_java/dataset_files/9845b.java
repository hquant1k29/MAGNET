public class GPTCloneBench  {

private static String merge (String[] strings)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int index;
		
    for (index = 0;
		 index < strings[0].length();
		 index++)  {
		
        for (int j = 0;
			 j < strings.length;
			 j++)  {
			
            if (index < strings[j].length())  {
				
                sb.append(strings[j].charAt(index));
					
            
				}
        
			}
    
		}
    return sb.toString ();
		

	}


}