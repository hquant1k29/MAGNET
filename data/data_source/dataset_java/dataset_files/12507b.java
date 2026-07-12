public class GPTCloneBench  {

 private static String merge (String...strings)  {
	
    String output = "";
		
    int minLen = Integer.MAX_VALUE;
		
    for (int i = 0;
		 i < strings.length;
		 i++)  {
		
        minLen = Math.min(minLen, strings[i].length());
			
    
		}
    for (int i = 0;
		 i < minLen;
		 i++)  {
		
        for (int j = 0;
			 j < strings.length;
			 j++)  {
			
            output += strings[j].charAt(i);
				
        
			}
    
		}
    return output;
		

	}


}