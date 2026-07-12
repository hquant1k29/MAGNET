public class GPTCloneBench  {

 public static String joinArray (String separator, String...values)  {
	 
    if (values.length == 0) return "";
		 
    String joinedStr = "";
		
    int totalSize = (values.length - 1) * separator.length();
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (values[i] == null) values[i] = "";
			
        else totalSize += values[i].length();
			
    
		}
    String[] joined = new String[totalSize];
		
    int count = 0;
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        for (int k = 0;
			 k < values[i].length();
			 k++)  {
			
            joined[count] = Character.toString(values[i].charAt(k));
				
            count++;
				
        
			}
        if (i != values.length -1)  {
			
            for (int l = 0;
				 l < separator.length();
				 l++)  {
				
                joined[count] = Character.toString(separator.charAt(l));
					
                count++;
					
            
				}
        
			}
    
		}
    for (int m = 0;
		 m < joined.length;
		 m++)  {
		
        joinedStr += joined[m];
			
    
		}
    return joinedStr;
		

	}


}