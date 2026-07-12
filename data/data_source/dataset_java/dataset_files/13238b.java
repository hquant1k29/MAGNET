public class GPTCloneBench  {

 public static String joinUtil (String separator, String...values)  {
	
    if (values.length == 0) return "";
		
    StringBuilder joined = new StringBuilder();
		
    int totalSize = 0;
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (values[i] == null) values[i] = "";
			
        else totalSize += values[i].length();
			
    
		}
    totalSize += (values.length - 1) * separator.length();
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        joined.append(values[i]);
			          if (i != values.length-1) 
            joined.append(separator);
			
    
		}
    return joined.toString();
		

	}


}