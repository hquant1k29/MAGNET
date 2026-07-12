public class GPTCloneBench  {

public static String join (String separator, String...values) 
 {
	
    int totalSize = 0;
		
    for (int i = 0;
		 
	i < values.length;
		 i ++) 
	 {
		
        if (values [i] == null) 
			values [i] = "";
			
		else 
			totalSize += values [i].length ();
			
    
		}
		
    int pos = 0;
		
    char [] joined = new char [totalSize];
		
    for (int i = 0, end = values.length;
		 
	i < end;
		 i ++) 
	 {
		
        System.arraycopy (values [i].toCharArray (), 0, joined, pos, values [i].length ());
			
        pos += values [i].length ();
			
        if (i < end-1)
		 {
			
            pos += separator.length();
				
            for (int j = 0;
				 j < separator.length();
				 j++)
			 {
				
                joined[pos-1] = separator.charAt(j);
					
            
				}
        
			}
    
		}
    return new String (joined);
		

	}


}