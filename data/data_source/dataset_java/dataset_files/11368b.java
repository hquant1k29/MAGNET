public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < longestStringLength(strings);
		 i++)  {
		
        for (String s : strings)  {
			
            if (s.length() > i)  {
				
                sb.append(s.charAt(i));
					
            
				}
        
			}
    
		}
    return sb.toString();
		

	}


}