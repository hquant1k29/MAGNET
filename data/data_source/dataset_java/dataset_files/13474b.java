public class GPTCloneBench  {

 public static String joinSplit (String separator, String...values)  {
	
    if (values.length == 0) return "";
		
    StringBuilder result = new StringBuilder();
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (i == values.length-1)
            result.append(values[i]);
			
        else
            result.append(values[i]).append(separator);
			
    
		}
    return result.toString();
		

	}


}