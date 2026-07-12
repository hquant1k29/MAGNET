public class GPTCloneBench  {

  private static String merge (String...strings)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (String str : strings)  {
		
        for (int i = 0;
			 i < str.length();
			 i++)  {
			
            sb.append(str.charAt(i));
				
        
			}
    
		}
    return sb.toString();
		

	}


}