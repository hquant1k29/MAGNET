public class GPTCloneBench  {

 private static String merge (String...strings)  {
	
    StringBuilder sb = new StringBuilder();
		
    int i, j;
		
    i = 0;
		
    j = 0;
		
    while (i < strings.length)  {
		
        while (j < strings[i].length())  {
			
            sb.append(strings[i].charAt(j));
				
            ++j;
				
        
			}
        ++i;
			
    
		} 
    return sb.toString();
		

	}


}