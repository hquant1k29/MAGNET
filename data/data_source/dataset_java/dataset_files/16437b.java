public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    try  {
		
        StringBuilder sb = new StringBuilder();
			
        for(int i = 0, max = Arrays.stream(strings)
                                    .max(Comparator.comparingInt(String::length)) 
                                    .orElseThrow(Exception::new)
                                    .length();
			 i < max;
			 i++)  {
			
            for(String s : strings) if(s.length() > i) sb.append(s.charAt(i));
				
        
			}
        return sb.toString();
			
    
		} catch (Exception e)  {
		
        return null;
			
    
		}

	}


}