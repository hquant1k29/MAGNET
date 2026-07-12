public class GPTCloneBench  {

 public static String join(String delimiter, String... values)  {
	
    
    if (values.length == 0) return "";
		
    int totalSize = (values.length - 1) * delimiter.length();
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (values[i] == null) values[i] = "";
			
        else totalSize += values[i].length();
			
    
		}
    StringBuilder joined = new StringBuilder(totalSize);
		
    for (int i = 0;
		 i < values.length - 1;
		 i++)  {
		
        joined.append(values[i]);
			
        joined.append(delimiter);
			
    
		}
    joined.append(values[values.length - 1]);
		
    return joined.toString();
		

	}


}