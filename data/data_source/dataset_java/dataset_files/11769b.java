public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < getLengthOfLongestString(strings);
		 i++)  {
		
        for (String string : strings)  {
			
            if (string.length() > i)  {
				
                sb.append(string.charAt(i));
					
            
				}
        
			}
    
		}
    return sb.toString();
		

	}


}