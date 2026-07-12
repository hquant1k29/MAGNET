public class GPTCloneBench  {

 private static String join (String delimiter, String...parts)  {
	
    String result = "";
		
    for(String part : parts)  {
		
        if (!isEmpty(part)) {
			 
            if (result.length() != 0) 
                result = result + delimiter;
				 
            result = result + part;
				 
        
			}
    
		}
    return result;
		

	}


}