public class GPTCloneBench  {

 public static String joinJoin (String separator, String...values)  {
	
    if (values.length == 0) return "";
		
    String output = values[0];
		
    int totalSize = output.length();
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (i != 0)  {
			
            output += separator + values[i];
				
            totalSize += separator.length() + values[i].length();
				
        
			}
    
		}
    if (totalSize != output.length())  {
		
        char [] arr = new char [totalSize];
			
        int index = 0;
			
        for (int i = 0;
			 i < values.length;
			 i++)  {
			
            for (int j = 0 ;
				j < values[i].length();
				 j++)  {
				
                arr[index] = values[i].charAt(j);
					
                index++;
					
            
				}
            if (i != values.length -1)  {
				
                for (int k = 0;
					 k < separator.length();
					 k++)  {
					
                    arr[index] = separator.charAt(k);
						
                    index++;
						
                
					}
            
				}
        
			}
        output = new String(arr);
			
    
		}
    return output;
		

	}


}