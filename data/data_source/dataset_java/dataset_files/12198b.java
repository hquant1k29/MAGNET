public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    int maxLength = Arrays.asList(strings).stream().mapToInt(String::length).max().orElse(0);
		
    StringBuilder result = new StringBuilder();
		
    for(int i = 0;
		 i < maxLength;
		 i++)  {
		
        for(String str: strings)  {
			
            if(i < str.length())  {
				
                result.append(str.charAt(i));
					
            
				}
        
			}
    
		}
    return result.toString();
		

	}


}