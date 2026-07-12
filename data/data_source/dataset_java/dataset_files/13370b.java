public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    String longest = Arrays.stream(strings).max(Comparator.comparing(String::length)).get();
		
    StringBuilder sb = new StringBuilder();
		
    for(int i = 0;
		 i < longest.length();
		 i++)  {
		
        for(String s: strings)  {
			
            if(s.length() > i) sb.append(s.charAt(i));
				
        
			}
    
		}
    return sb.toString();
		

	}


}