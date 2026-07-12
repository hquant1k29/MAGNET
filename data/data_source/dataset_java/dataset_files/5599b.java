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
		
    for (int i = 0, end = values.length - 1;
		 
	i < end;
		 i ++) 
	 {
		
        System.arraycopy (values [i].toCharArray (), 0, joined, pos, values [i].length ());
			
        pos += values [i].length ();
			
    
		}
	
    System.arraycopy (values [values.length - 1].toCharArray (), 0, joined, pos, values [values.length - 1].length ());
		
    return new String (joined);
		

	}


}