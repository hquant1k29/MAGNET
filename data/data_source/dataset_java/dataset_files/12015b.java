public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    int maxLength = Arrays.stream(strings).map(String::length).max().orElse(0);
		
    StringBuilder sb = new StringBuilder();
		
    IntStream.range(0, maxLength).forEach(index ->  {
		
        Arrays.stream(strings).forEach(s ->  {
			
            if (s.length() > index)  {
				
                sb.append(s.charAt(index));
					
            
				}
        
			});
			
    
		});
		
    return sb.toString();
		

	}


}