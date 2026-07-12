public class GPTCloneBench  {

 
 
public static String merge(String... strings)  {
	
    StringBuilder sb = new StringBuilder();
		
    String longestString = Arrays.stream(strings).max(Comparator.comparingInt(String::length)).orElse("");
		
    for (int i = 0;
		 i < longestString.length();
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