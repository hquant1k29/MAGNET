public class GPTCloneBench  {

 private static String merge (String...strings)  {
	
    StringBuilder sb = new StringBuilder();
		
    int len;
		 
    len = Math.min(strings[0].length(), strings[1].length());
		
    for (int i = 0;
		 i < len;
		 i++) {
		
        sb.append(strings[0].charAt(i));
			
        sb.append(strings[1].charAt(i));
			
    
		} 
    return sb.toString();
		

	}


}