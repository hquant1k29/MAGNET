public class GPTCloneBench  {

 public static String joinBy (String separator, String... values)  {
	
    if (values.length == 0) return "";
		 
    int size = (values.length - 1) * separator.length();
		
    for (int i = 0;
		 i < values.length;
		 i++)
        size += values[i].length();
		
    char[] joined = new char[size];
		
    int count = 0;
		    
    for (int i = 0;
		 i < values.length;
		 i++) {
		
        for (int j= 0;
			 j < values[i].length();
			 j++)
            joined[count++] = values[i].charAt(j);
			
        if (i < values.length - 1)
            for (int j = 0;
			 j < separator.length();
			 j++)
                joined[count++] = separator.charAt(j);
			
    
		}
    return new String(joined);
		

	}


}