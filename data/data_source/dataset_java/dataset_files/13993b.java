public class GPTCloneBench  {

 private static String merge (String...strings)  {
	
    String output = "";
		
    int minLen = strings[0].length();
		 
    for (int i = 0;
		 i < strings.length - 1;
		 i++) {
		
        minLen = Math.min(minLen, strings[i+1].length());
			
    
		}
    for (int i = 0;
		 i < minLen;
		 i++) {
		
        for (int j = 0;
			 j < strings.length ;
			 j++) {
			 
            output += strings[j].charAt(i);
				
        
			}
    
		}
    return output;
		

	}


}