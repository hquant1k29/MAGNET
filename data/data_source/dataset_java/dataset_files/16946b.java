public class GPTCloneBench  {

 private static String merge (String...strings)  {
	
    String output = "";
		
    int arrSize;
		 
    arrSize = strings.length;
		
    for (int i = 0;
		 i < strings[0].length();
		 i++) {
		
        for (int j = 0;
			 j < arrSize ;
			 j++) {
			 
            if (i < strings[j].length()) {
				
                output += strings[j].charAt(i);
					
            
				}
        
			}
    
		} 
    return output;
		

	}


}