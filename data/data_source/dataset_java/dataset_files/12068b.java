public class GPTCloneBench  {

public int maxBlock(String str)
 {
	
    int result = 0;
		
    for(int i=0;
		 i<str.length();
		)
     {
		
        int count = 1;
			
        char character = str.charAt(i);
			
        for(i++;
			 i<str.length() && character==str.charAt(i);
			 ++i, ++count);
			
        result = count>result ? count : result;
			
    
		}
    return result;
		

	}


}