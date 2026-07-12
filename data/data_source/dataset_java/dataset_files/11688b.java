public class GPTCloneBench  {

  public static String joinSeparator(String separator, String...values)  {
	
    StringBuilder result = new StringBuilder();
		
    if (values.length == 0) return "";
		
    result.append(values[0]);
		
    for (int i = 1;
		 i < values.length;
		 i++) {
		
        if (values[i] == null)  {
			
            result.append(separator).append("");
				
        
			} else  {
			
            result.append(separator).append(values[i]);
				
        
			}
    
		}
    return result.toString();
		

	}


}