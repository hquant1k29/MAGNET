public class GPTCloneBench  {

 private static String merge (String...strings)  {
	
    String output = "";
		
    int len;
		 
    len = Math.min(strings[0].length(), strings[1].length());
		
    for (int i = 0;
		 i < len;
		 i++) {
		
        output += strings[0].charAt(i);
			
        output += strings[1].charAt(i);
			
    
		} 
    return output;
		

	}


}