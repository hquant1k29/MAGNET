public class GPTCloneBench  {

 public static String joinParts (String separator, String...values)  {
	
    if (values.length == 0) return "";
		 
    String result = values[0];
		
    for (int i = 1;
		 i < values.length;
		 i++)  {
		
        if (values[i] == null)
            result += separator;
			
        else
            result += separator + values[i];
			
    
		}
    return result;
		

	}


}